/*
 * This file is part of the More Statistics project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2023  Fallen_Breath and contributors
 *
 * More Statistics is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * More Statistics is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with More Statistics.  If not, see <https://www.gnu.org/licenses/>.
 */

package me.fallenbreath.morestatistics.mixins.core;

import com.mojang.brigadier.CommandDispatcher;
import me.fallenbreath.morestatistics.MoreStatisticsCommand;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//#if MC >= 26.4
//$$ import com.llamalad7.mixinextras.sugar.Local;
//#else
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
//#endif

@Mixin(Commands.class)
public abstract class CommandManagerMixin
{
	//#if MC >= 26.4
	//$$ @Inject(method = "registerVanillaCommands", at = @At("TAIL"))
	//$$ private static void registerMoreStatisticsCommand(CallbackInfo ci, @Local(argsOnly = true) CommandDispatcher<CommandSourceStack> dispatcher)
	//$$ {
	//$$ 	MoreStatisticsCommand.registerCommand(dispatcher);
	//$$ }
	//#else
	@Shadow @Final private CommandDispatcher<CommandSourceStack> dispatcher;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void registerMoreStatisticsCommand(CallbackInfo ci)
	{
		MoreStatisticsCommand.registerCommand(this.dispatcher);
	}
	//#endif
}
