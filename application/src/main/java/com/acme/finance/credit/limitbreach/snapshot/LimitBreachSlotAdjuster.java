package com.acme.finance.credit.limitbreach.snapshot;

/** One step of the limit breach slot calculation. */
public interface LimitBreachSlotAdjuster {
    String describe();

    double adjust(LimitBreachSlot item, double value);
}
