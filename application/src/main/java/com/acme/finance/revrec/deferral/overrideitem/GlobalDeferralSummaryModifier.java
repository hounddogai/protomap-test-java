package com.acme.finance.revrec.deferral.overrideitem;

/** One step of the global deferral summary calculation. */
public interface GlobalDeferralSummaryModifier {
    String describe();

    double adjust(GlobalDeferralSummary item, double value);
}
