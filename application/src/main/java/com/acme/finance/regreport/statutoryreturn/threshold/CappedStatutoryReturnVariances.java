package com.acme.finance.regreport.statutoryreturn.threshold;

public final class CappedStatutoryReturnVariances {
    private CappedStatutoryReturnVariances() {}

    /** Starts a capped statutory return variance in status proposed. */
    public static CappedStatutoryReturnVariance newCappedStatutoryReturnVariance(String code, String label) {
        return new CappedStatutoryReturnVariance(code, label, "", 0, 0.0, CappedStatutoryReturnVarianceStatus.PROPOSED);
    }
}
