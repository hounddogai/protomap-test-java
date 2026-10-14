package com.acme.finance.revrec.deferral.adjustment;

/** One step of the default deferral segment calculation. */
public interface DefaultDeferralSegmentFactor {
    String describe();

    double adjust(DefaultDeferralSegment item, double value);
}
