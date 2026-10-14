package com.acme.finance.revrec.deferral.slot;

/** One step of the deferral segment calculation. */
public interface DeferralSegmentFactor {
    String describe();

    double adjust(DeferralSegment item, double value);
}
