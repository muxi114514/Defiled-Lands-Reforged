package lykrast.defiledlands.client.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

/** The scarlite armor. Leggings and boots are both parts of the legs, so {@link #setupForSlot} shows the right one. */
public class ScarliteArmorModel extends HumanoidModel<LivingEntity> {
    private static final String HELM = "helm";
    private static final String CUIRASS = "cuirass";
    private static final String RIGHT_PAULDRON = "right_pauldron";
    private static final String LEFT_PAULDRON = "left_pauldron";
    private static final String RIGHT_GREAVE = "right_greave";
    private static final String LEFT_GREAVE = "left_greave";
    private static final String RIGHT_BOOT = "right_boot";
    private static final String LEFT_BOOT = "left_boot";
    private final ModelPart rightGreave;
    private final ModelPart leftGreave;
    private final ModelPart rightBoot;
    private final ModelPart leftBoot;

    public ScarliteArmorModel(ModelPart root) {
        super(root, RenderType::armorCutoutNoCull);
        this.rightGreave = this.rightLeg.getChild(RIGHT_GREAVE);
        this.leftGreave = this.leftLeg.getChild(LEFT_GREAVE);
        this.rightBoot = this.rightLeg.getChild(RIGHT_BOOT);
        this.leftBoot = this.leftLeg.getChild(LEFT_BOOT);
    }

    public static LayerDefinition createArmorLayer(CubeDeformation deformation) {
        MeshDefinition mesh = HumanoidModel.createMesh(deformation, 0.0F);
        PartDefinition root = mesh.getRoot();
        root.getChild("head")
            .addOrReplaceChild(
                HELM,
                CubeListBuilder.create()
                    .texOffs(0, 64)
                    .addBox(-5.0F, -9.25F, -3.0F, 10.0F, 8.0F, 8.0F)
                    .texOffs(16, 80)
                    .addBox(4.0F, -5.25F, -5.0F, 1.0F, 4.0F, 2.0F)
                    .texOffs(0, 64)
                    .addBox(-5.0F, -5.25F, -5.0F, 1.0F, 4.0F, 2.0F)
                    .texOffs(48, 86)
                    .addBox(-5.0F, -9.25F, -5.0F, 10.0F, 4.0F, 2.0F)
                    .texOffs(0, 80)
                    .addBox(-1.0F, -10.25F, -6.0F, 2.0F, 5.0F, 12.0F)
                    .texOffs(49, 113)
                    .addBox(5.0F, -6.25F, -4.0F, 1.0F, 2.0F, 9.0F)
                    .texOffs(29, 113)
                    .addBox(6.0F, -6.25F, -3.0F, 1.0F, 2.0F, 9.0F)
                    .texOffs(42, 75)
                    .addBox(-6.0F, -6.25F, -4.0F, 1.0F, 2.0F, 9.0F)
                    .texOffs(0, 110)
                    .addBox(-7.0F, -6.25F, -3.0F, 1.0F, 2.0F, 9.0F)
                    .texOffs(16, 92)
                    .addBox(-1.0F, -11.25F, -5.0F, 2.0F, 1.0F, 12.0F),
                PartPose.ZERO
            );
        root.getChild("body")
            .addOrReplaceChild(
                CUIRASS,
                CubeListBuilder.create()
                    .texOffs(16, 80)
                    .addBox(-5.0F, -0.1F, -3.0F, 10.0F, 6.0F, 6.0F)
                    .texOffs(32, 92)
                    .addBox(-5.0F, 5.9F, -2.5F, 10.0F, 6.0F, 5.0F),
                PartPose.ZERO
            );
        root.getChild("right_arm")
            .addOrReplaceChild(
                RIGHT_PAULDRON,
                CubeListBuilder.create()
                    .texOffs(36, 64)
                    .addBox(-3.9F, -2.75F, -3.0F, 5.0F, 5.0F, 6.0F)
                    .texOffs(73, 70)
                    .addBox(-3.65F, 4.25F, -2.5F, 5.0F, 5.0F, 5.0F)
                    .texOffs(56, 97)
                    .addBox(-4.9F, -2.75F, -2.0F, 1.0F, 2.0F, 6.0F)
                    .texOffs(16, 97)
                    .addBox(-4.65F, 4.25F, -1.75F, 1.0F, 2.0F, 5.0F),
                PartPose.ZERO
            );
        root.getChild("left_arm")
            .addOrReplaceChild(
                LEFT_PAULDRON,
                CubeListBuilder.create()
                    .mirror()
                    .texOffs(0, 99)
                    .addBox(-1.1F, -2.75F, -3.0F, 5.0F, 5.0F, 6.0F)
                    .texOffs(93, 72)
                    .addBox(3.9F, -2.75F, -2.0F, 1.0F, 2.0F, 6.0F)
                    .texOffs(0, 80)
                    .addBox(3.65F, 4.25F, -1.75F, 1.0F, 2.0F, 5.0F)
                    .texOffs(53, 70)
                    .addBox(-1.35F, 4.25F, -2.5F, 5.0F, 5.0F, 5.0F),
                PartPose.ZERO
            );
        PartDefinition rightLeg = root.getChild("right_leg");
        PartDefinition leftLeg = root.getChild("left_leg");
        rightLeg.addOrReplaceChild(RIGHT_GREAVE, CubeListBuilder.create().texOffs(108, 100).addBox(-2.7F, 0.1F, -2.5F, 5.0F, 9.0F, 5.0F), PartPose.ZERO);
        leftLeg.addOrReplaceChild(
            LEFT_GREAVE, CubeListBuilder.create().mirror().texOffs(108, 114).addBox(-2.3F, 0.1F, -2.5F, 5.0F, 9.0F, 5.0F), PartPose.ZERO
        );
        rightLeg.addOrReplaceChild(
            RIGHT_BOOT,
            CubeListBuilder.create()
                .texOffs(15, 115)
                .addBox(-3.71F, 7.25F, -2.0F, 1.0F, 2.0F, 6.0F)
                .texOffs(28, 64)
                .addBox(-2.71F, 6.25F, -3.0F, 5.0F, 2.0F, 2.0F)
                .texOffs(38, 103)
                .addBox(-2.71F, 8.25F, -3.0F, 5.0F, 4.0F, 6.0F),
            PartPose.ZERO
        );
        leftLeg.addOrReplaceChild(
            LEFT_BOOT,
            CubeListBuilder.create()
                .texOffs(36, 75)
                .addBox(-2.29F, 6.25F, -3.0F, 5.0F, 2.0F, 2.0F)
                .texOffs(16, 105)
                .addBox(-2.29F, 8.25F, -3.0F, 5.0F, 4.0F, 6.0F)
                .texOffs(40, 113)
                .addBox(2.79F, 7.25F, -2.0F, 1.0F, 2.0F, 6.0F),
            PartPose.ZERO
        );
        return LayerDefinition.create(mesh, 128, 128);
    }

    public void setupForSlot(EquipmentSlot slot) {
        this.setAllVisible(false);
        switch (slot) {
            case HEAD:
                this.head.visible = true;
                this.hat.visible = true;
                break;
            case CHEST:
                this.body.visible = true;
                this.rightArm.visible = true;
                this.leftArm.visible = true;
                break;
            case LEGS:
                this.setLegsVisible(true, false);
                break;
            case FEET:
                this.setLegsVisible(false, true);
        }
    }

    private void setLegsVisible(boolean greaves, boolean boots) {
        this.rightLeg.visible = true;
        this.leftLeg.visible = true;
        this.rightGreave.visible = greaves;
        this.leftGreave.visible = greaves;
        this.rightBoot.visible = boots;
        this.leftBoot.visible = boots;
    }
}
