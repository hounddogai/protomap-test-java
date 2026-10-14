package com.acme.finance.revrec.deferral.request;

/** One step of the deferral request calculation. */
public interface DeferralRequestAdjuster {
    String describe();

    double adjust(DeferralRequest item, double value);
}
