package com.acme.finance.investor.capitalcall.primarycallestimate;

public final class RollingCapitalCallEstimates {
    private RollingCapitalCallEstimates() {}

    /** Starts a rolling capital call estimate in status requested. */
    public static RollingCapitalCallEstimate newRollingCapitalCallEstimate(String code, String label) {
        return new RollingCapitalCallEstimate(code, label, 0.0, "", 0, "", RollingCapitalCallEstimateStatus.REQUESTED);
    }
}
