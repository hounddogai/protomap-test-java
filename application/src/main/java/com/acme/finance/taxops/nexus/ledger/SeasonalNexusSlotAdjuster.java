package com.acme.finance.taxops.nexus.ledger;

/** One step of the seasonal nexus slot calculation. */
public interface SeasonalNexusSlotAdjuster {
    String describe();

    double adjust(SeasonalNexusSlot item, double value);
}
