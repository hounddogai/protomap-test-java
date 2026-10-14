package com.acme.finance.credit.covenant.allocation;

public final class LenientCovenantBaselines {
    private LenientCovenantBaselines() {}

    /** Starts a lenient covenant baseline in status new. */
    public static LenientCovenantBaseline newLenientCovenantBaseline(String code, String name) {
        return new LenientCovenantBaseline(
                code,
                name,
                "",
                false,
                "",
                "",
                0.0,
                "",
                "",
                false,
                0.0,
                LenientCovenantBaselineStatus.NEW);
    }
}
