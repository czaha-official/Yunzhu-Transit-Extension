package top.xfunny.mod.client.render;

import org.mtr.mapping.holder.Identifier;
import org.mtr.mapping.mapper.BlockEntityRenderer;
import top.xfunny.mod.Init;
import top.xfunny.mod.block.base.LiftButtonsBase;

public class RenderHitachiVIB15Button<T extends LiftButtonsBase.BlockEntityBase> extends RenderHitachiVIB673Button<T> {

    private static final Identifier BUTTON_UP_TEXTURE = new Identifier(Init.MOD_ID, "textures/block/hitachi_vib15_pl_up.png");
    private static final Identifier LIGHT_UP_TEXTURE = new Identifier(Init.MOD_ID, "textures/block/hitachi_vib15_pl_up_light.png");
    private static final Identifier BUTTON_DOWN_TEXTURE = new Identifier(Init.MOD_ID, "textures/block/hitachi_vib15_pl_down.png");
    private static final Identifier LIGHT_DOWN_TEXTURE = new Identifier(Init.MOD_ID, "textures/block/hitachi_vib15_pl_down_light.png");

    public RenderHitachiVIB15Button(BlockEntityRenderer.Argument dispatcher) {
        super(dispatcher, -0.10F / 1026,
                BUTTON_UP_TEXTURE, LIGHT_UP_TEXTURE, BUTTON_DOWN_TEXTURE, LIGHT_DOWN_TEXTURE);
    }
}
