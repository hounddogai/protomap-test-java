package com.acme.finance.closeops.consolidation.cycle;

/** One step of the consolidation cycle calculation. */
public interface ConsolidationCycleModifier {
    String describe();

    double adjust(ConsolidationCycle item, double value);
}
