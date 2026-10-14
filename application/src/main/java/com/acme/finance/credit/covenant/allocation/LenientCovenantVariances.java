package com.acme.finance.credit.covenant.allocation;

public final class LenientCovenantVariances {
    private LenientCovenantVariances() {}

    /** Starts a lenient covenant variance in status proposed. */
    public static LenientCovenantVariance newLenientCovenantVariance(String code, String label) {
        return new LenientCovenantVariance(
                code,
                label,
                0,
                0.0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                LenientCovenantVarianceStatus.PROPOSED);
    }
}
