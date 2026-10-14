package com.acme.finance.closeops.consolidation.snapshot;

/** One step of the tiered consolidation rule calculation. */
public interface TieredConsolidationRuleFactor {
    String describe();

    double adjust(TieredConsolidationRule item, double value);
}
