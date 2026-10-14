package com.acme.finance.leasing.rightofuse.tier;

public final class RightOfUseOverrides {
    private RightOfUseOverrides() {}

    /** Starts a right of use override in status created. */
    public static RightOfUseOverride newRightOfUseOverride(String code, String label) {
        return new RightOfUseOverride(code, label, 0.0, 0.0, 0.0, "", 0, RightOfUseOverrideStatus.CREATED);
    }
}
