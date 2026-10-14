package com.acme.finance.closeops.elimination.cycle;

public final class EliminationVariances {
    private EliminationVariances() {}

    /** Starts a elimination variance in status new. */
    public static EliminationVariance newEliminationVariance(String code, String name) {
        return new EliminationVariance(
                code,
                name,
                "",
                0.0,
                0,
                false,
                false,
                0,
                0.0,
                0.0,
                EliminationVarianceStatus.NEW);
    }
}
