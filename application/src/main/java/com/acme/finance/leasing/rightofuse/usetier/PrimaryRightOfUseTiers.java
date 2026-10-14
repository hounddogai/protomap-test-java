package com.acme.finance.leasing.rightofuse.usetier;

public final class PrimaryRightOfUseTiers {
    private PrimaryRightOfUseTiers() {}

    /** Starts a primary right of use tier in status idle. */
    public static PrimaryRightOfUseTier newPrimaryRightOfUseTier(String code, String title) {
        return new PrimaryRightOfUseTier(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                false,
                "",
                "",
                0.0,
                0.0,
                PrimaryRightOfUseTierStatus.IDLE);
    }
}
