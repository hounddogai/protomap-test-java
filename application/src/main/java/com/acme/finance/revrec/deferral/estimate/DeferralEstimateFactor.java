package com.acme.finance.revrec.deferral.estimate;

/** One step of the deferral estimate calculation. */
public interface DeferralEstimateFactor {
    String describe();

    double adjust(DeferralEstimate item, double value);
}
