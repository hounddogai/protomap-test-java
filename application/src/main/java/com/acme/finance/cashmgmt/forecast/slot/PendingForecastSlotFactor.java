package com.acme.finance.cashmgmt.forecast.slot;

/** One step of the pending forecast slot calculation. */
public interface PendingForecastSlotFactor {
    String describe();

    double adjust(PendingForecastSlot item, double value);
}
