package com.acme.finance.leasing.remeasurement.proposal;

/** One step of the remeasurement template calculation. */
public interface RemeasurementTemplateModifier {
    String describe();

    double adjust(RemeasurementTemplate item, double value);
}
