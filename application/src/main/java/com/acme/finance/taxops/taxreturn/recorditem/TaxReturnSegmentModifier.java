package com.acme.finance.taxops.taxreturn.recorditem;

/** One step of the tax return segment calculation. */
public interface TaxReturnSegmentModifier {
    String describe();

    double adjust(TaxReturnSegment item, double value);
}
