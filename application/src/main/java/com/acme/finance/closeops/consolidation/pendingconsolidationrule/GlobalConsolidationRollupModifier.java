package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

/** One step of the global consolidation rollup calculation. */
public interface GlobalConsolidationRollupModifier {
    String describe();

    double adjust(GlobalConsolidationRollup item, double value);
}
