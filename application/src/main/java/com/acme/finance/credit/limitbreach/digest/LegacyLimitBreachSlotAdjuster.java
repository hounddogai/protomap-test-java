package com.acme.finance.credit.limitbreach.digest;

/** One step of the legacy limit breach slot calculation. */
public interface LegacyLimitBreachSlotAdjuster {
    String describe();

    double adjust(LegacyLimitBreachSlot item, double value);
}
