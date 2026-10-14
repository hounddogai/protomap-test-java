package com.acme.finance.taxops.taxlot.allocation;

/** One step of the tax lot summary calculation. */
public interface TaxLotSummaryModifier {
    String describe();

    double adjust(TaxLotSummary item, double value);
}
