package com.larvey.farwheel.create.fixes;

import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.logistics.factoryBoard.FactoryPanelBlock;
import dev.engine_room.flywheel.api.instance.InstancerProvider;
import dev.engine_room.flywheel.lib.instance.InstanceTypes;
import dev.engine_room.flywheel.lib.model.Models;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

/** Factory gauge, Create only adds its panels from the block entity */
public class FactoryGauge {
	public static void add(InstancerProvider instancerProvider, BlockState blockState) {
		instancerProvider.instancer(InstanceTypes.TRANSFORMED, Models.partial(AllPartialModels.FACTORY_PANEL)).createInstance()
			.center()
			.rotateY(FactoryPanelBlock.getYRot(blockState))
			.rotateX(FactoryPanelBlock.getXRot(blockState) + Mth.HALF_PI)
			.rotateY(Mth.PI)
			.uncenter()
			// Bottom left corner
			.translate(0.5f, 0, 0);
	}
}
