package com.acme.finance.closeops.consolidation.consolidationtarget;

/** One step of the consolidation threshold calculation. */
public interface ConsolidationThresholdAdjuster {
    String describe();

    double adjust(ConsolidationThreshold item, double value);
}
