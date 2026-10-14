package com.acme.finance.leasing.remeasurement.checkpoint;

/** One step of the remeasurement audit calculation. */
public interface RemeasurementAuditModifier {
    String describe();

    double adjust(RemeasurementAudit item, double value);
}
