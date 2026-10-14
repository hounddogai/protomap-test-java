package com.acme.finance.credit.creditline.proposal;

/** One step of the credit line segment calculation. */
public interface CreditLineSegmentModifier {
    String describe();

    double adjust(CreditLineSegment item, double value);
}
