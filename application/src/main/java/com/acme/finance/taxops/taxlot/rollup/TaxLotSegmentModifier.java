package com.acme.finance.taxops.taxlot.rollup;

/** One step of the tax lot segment calculation. */
public interface TaxLotSegmentModifier {
    String describe();

    double adjust(TaxLotSegment item, double value);
}
