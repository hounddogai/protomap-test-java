package com.acme.finance.cashmgmt.forecast.policy;

public final class ForecastProposals {
    private ForecastProposals() {}

    /** Starts a forecast proposal in status new. */
    public static ForecastProposal newForecastProposal(String code, String label) {
        return new ForecastProposal(code, label, 0, 0, false, 0.0, "", 0.0, 0, ForecastProposalStatus.NEW);
    }
}
