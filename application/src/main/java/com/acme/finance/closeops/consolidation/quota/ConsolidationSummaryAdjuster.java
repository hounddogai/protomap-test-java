package com.acme.finance.closeops.consolidation.quota;

/** One step of the consolidation summary calculation. */
public interface ConsolidationSummaryAdjuster {
    String describe();

    double adjust(ConsolidationSummary item, double value);
}
