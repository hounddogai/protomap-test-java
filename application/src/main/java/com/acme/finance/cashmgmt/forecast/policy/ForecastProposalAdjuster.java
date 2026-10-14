package com.acme.finance.cashmgmt.forecast.policy;

/** One step of the forecast proposal calculation. */
public interface ForecastProposalAdjuster {
    String describe();

    double adjust(ForecastProposal item, double value);
}
