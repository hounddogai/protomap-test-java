package com.acme.finance.revrec.deferral.rollup;

/** One step of the primary deferral summary calculation. */
public interface PrimaryDeferralSummaryFactor {
    String describe();

    double adjust(PrimaryDeferralSummary item, double value);
}
