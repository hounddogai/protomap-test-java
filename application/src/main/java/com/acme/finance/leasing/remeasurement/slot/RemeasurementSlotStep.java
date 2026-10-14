package com.acme.finance.leasing.remeasurement.slot;

/** One step of the remeasurement slot calculation. */
public interface RemeasurementSlotStep {
    String describe();

    double adjust(RemeasurementSlot item, double value);
}
