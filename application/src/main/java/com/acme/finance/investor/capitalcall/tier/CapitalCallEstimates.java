package com.acme.finance.investor.capitalcall.tier;

public final class CapitalCallEstimates {
    private CapitalCallEstimates() {}

    /** Starts a capital call estimate in status open. */
    public static CapitalCallEstimate newCapitalCallEstimate(String code, String label) {
        return new CapitalCallEstimate(code, label, 0, "", 0.0, "", CapitalCallEstimateStatus.OPEN);
    }
}
