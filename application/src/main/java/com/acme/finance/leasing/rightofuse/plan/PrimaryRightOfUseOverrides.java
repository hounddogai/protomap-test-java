package com.acme.finance.leasing.rightofuse.plan;

public final class PrimaryRightOfUseOverrides {
    private PrimaryRightOfUseOverrides() {}

    /** Starts a primary right of use override in status requested. */
    public static PrimaryRightOfUseOverride newPrimaryRightOfUseOverride(String code, String title) {
        return new PrimaryRightOfUseOverride(
                code,
                title,
                "",
                "",
                "",
                0,
                "",
                0,
                false,
                "",
                PrimaryRightOfUseOverrideStatus.REQUESTED);
    }
}
