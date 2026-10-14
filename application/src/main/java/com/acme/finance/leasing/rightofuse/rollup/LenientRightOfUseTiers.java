package com.acme.finance.leasing.rightofuse.rollup;

public final class LenientRightOfUseTiers {
    private LenientRightOfUseTiers() {}

    /** Starts a lenient right of use tier in status idle. */
    public static LenientRightOfUseTier newLenientRightOfUseTier(String code, String label) {
        return new LenientRightOfUseTier(
                code,
                label,
                0.0,
                0,
                "",
                0,
                "",
                0,
                "",
                "",
                0,
                LenientRightOfUseTierStatus.IDLE);
    }
}
