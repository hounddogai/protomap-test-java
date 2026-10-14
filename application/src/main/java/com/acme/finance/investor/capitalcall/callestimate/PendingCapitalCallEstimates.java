package com.acme.finance.investor.capitalcall.callestimate;

public final class PendingCapitalCallEstimates {
    private PendingCapitalCallEstimates() {}

    /** Starts a pending capital call estimate in status new. */
    public static PendingCapitalCallEstimate newPendingCapitalCallEstimate(String code, String title) {
        return new PendingCapitalCallEstimate(code, title, "", 0, "", PendingCapitalCallEstimateStatus.NEW);
    }
}
