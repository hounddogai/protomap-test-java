package com.acme.finance.revrec.deferral.rollup;

/** One step of the capped deferral template calculation. */
public interface CappedDeferralTemplateStep {
    String describe();

    double adjust(CappedDeferralTemplate item, double value);
}
