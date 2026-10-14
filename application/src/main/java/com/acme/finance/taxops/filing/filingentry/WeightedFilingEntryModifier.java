package com.acme.finance.taxops.filing.filingentry;

/** One step of the weighted filing entry calculation. */
public interface WeightedFilingEntryModifier {
    String describe();

    double adjust(WeightedFilingEntry item, double value);
}
