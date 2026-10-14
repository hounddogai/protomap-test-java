package com.acme.finance.leasing.rightofuse.snapshot;

public final class RightOfUseTargets {
    private RightOfUseTargets() {}

    /** Starts a right of use target in status requested. */
    public static RightOfUseTarget newRightOfUseTarget(String code, String name) {
        return new RightOfUseTarget(code, name, 0.0, "", 0, "", 0, "", false, RightOfUseTargetStatus.REQUESTED);
    }
}
