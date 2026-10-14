package com.acme.finance.closeops.consolidation.digest;

/** One step of the consolidation entry calculation. */
public interface ConsolidationEntryFactor {
    String describe();

    double adjust(ConsolidationEntry item, double value);
}
