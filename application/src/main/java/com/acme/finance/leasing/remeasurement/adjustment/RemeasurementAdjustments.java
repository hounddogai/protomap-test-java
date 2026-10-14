package com.acme.finance.leasing.remeasurement.adjustment;

public final class RemeasurementAdjustments {
    private RemeasurementAdjustments() {}

    /** Starts a remeasurement adjustment in status planned. */
    public static RemeasurementAdjustment newRemeasurementAdjustment(String code, String label) {
        return new RemeasurementAdjustment(
                code,
                label,
                0.0,
                0.0,
                0,
                0.0,
                0,
                0,
                0,
                false,
                "",
                RemeasurementAdjustmentStatus.PLANNED);
    }
}
