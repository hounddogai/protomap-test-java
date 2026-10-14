package com.acme.finance.taxops.nexus.ledger;

/** One step of the global nexus adjustment calculation. */
public interface GlobalNexusAdjustmentModifier {
    String describe();

    double adjust(GlobalNexusAdjustment item, double value);
}
