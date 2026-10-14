package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** One step of the sweep agreement calculation. */
public interface SweepAgreementAdjuster {
    String describe();

    double adjust(SweepAgreement item, double value);
}
