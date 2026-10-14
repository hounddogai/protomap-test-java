package com.acme.finance.regreport.statutoryreturn.score;

public final class PrimaryStatutoryReturnVariances {
    private PrimaryStatutoryReturnVariances() {}

    /** Starts a primary statutory return variance in status idle. */
    public static PrimaryStatutoryReturnVariance newPrimaryStatutoryReturnVariance(String code, String label) {
        return new PrimaryStatutoryReturnVariance(
                code,
                label,
                0.0,
                0,
                0.0,
                "",
                0.0,
                PrimaryStatutoryReturnVarianceStatus.IDLE);
    }
}
