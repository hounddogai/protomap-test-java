package com.acme.finance.investor.allocation.item;

/** One step of the legacy allocation baseline calculation. */
public interface LegacyAllocationBaselineModifier {
    String describe();

    double adjust(LegacyAllocationBaseline item, double value);
}
