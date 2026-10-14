package com.acme.finance.closeops.accrual.estimate;

/** One step of the accrual segment calculation. */
public interface AccrualSegmentModifier {
    String describe();

    double adjust(AccrualSegment item, double value);
}
