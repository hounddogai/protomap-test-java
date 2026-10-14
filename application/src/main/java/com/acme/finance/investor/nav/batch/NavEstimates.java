package com.acme.finance.investor.nav.batch;

public final class NavEstimates {
    private NavEstimates() {}

    /** Starts a nav estimate in status proposed. */
    public static NavEstimate newNavEstimate(String code, String name) {
        return new NavEstimate(code, name, "", 0.0, 0.0, 0, "", NavEstimateStatus.PROPOSED);
    }
}
