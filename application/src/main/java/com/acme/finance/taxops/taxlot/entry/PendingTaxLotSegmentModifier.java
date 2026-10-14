package com.acme.finance.taxops.taxlot.entry;

/** One step of the pending tax lot segment calculation. */
public interface PendingTaxLotSegmentModifier {
    String describe();

    double adjust(PendingTaxLotSegment item, double value);
}
