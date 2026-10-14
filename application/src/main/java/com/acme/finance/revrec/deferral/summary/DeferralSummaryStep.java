package com.acme.finance.revrec.deferral.summary;

/** One step of the deferral summary calculation. */
public interface DeferralSummaryStep {
    String describe();

    double adjust(DeferralSummary item, double value);
}
