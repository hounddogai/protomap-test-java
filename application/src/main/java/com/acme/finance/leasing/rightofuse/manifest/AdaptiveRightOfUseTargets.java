package com.acme.finance.leasing.rightofuse.manifest;

public final class AdaptiveRightOfUseTargets {
    private AdaptiveRightOfUseTargets() {}

    /** Starts a adaptive right of use target in status draft. */
    public static AdaptiveRightOfUseTarget newAdaptiveRightOfUseTarget(String code, String label) {
        return new AdaptiveRightOfUseTarget(
                code,
                label,
                false,
                "",
                "",
                0.0,
                0,
                0.0,
                AdaptiveRightOfUseTargetStatus.DRAFT);
    }
}
