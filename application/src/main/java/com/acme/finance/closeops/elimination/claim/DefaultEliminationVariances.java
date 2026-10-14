package com.acme.finance.closeops.elimination.claim;

public final class DefaultEliminationVariances {
    private DefaultEliminationVariances() {}

    /** Starts a default elimination variance in status planned. */
    public static DefaultEliminationVariance newDefaultEliminationVariance(String code, String title) {
        return new DefaultEliminationVariance(
                code,
                title,
                false,
                0,
                "",
                0.0,
                "",
                0,
                DefaultEliminationVarianceStatus.PLANNED);
    }
}
