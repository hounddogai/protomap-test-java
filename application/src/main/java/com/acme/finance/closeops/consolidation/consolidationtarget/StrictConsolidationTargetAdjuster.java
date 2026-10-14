package com.acme.finance.closeops.consolidation.consolidationtarget;

/** One step of the strict consolidation target calculation. */
public interface StrictConsolidationTargetAdjuster {
    String describe();

    double adjust(StrictConsolidationTarget item, double value);
}
