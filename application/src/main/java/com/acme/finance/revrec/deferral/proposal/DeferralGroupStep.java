package com.acme.finance.revrec.deferral.proposal;

/** One step of the deferral group calculation. */
public interface DeferralGroupStep {
    String describe();

    double adjust(DeferralGroup item, double value);
}
