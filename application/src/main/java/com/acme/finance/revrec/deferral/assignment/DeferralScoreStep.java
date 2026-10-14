package com.acme.finance.revrec.deferral.assignment;

/** One step of the deferral score calculation. */
public interface DeferralScoreStep {
    String describe();

    double adjust(DeferralScore item, double value);
}
