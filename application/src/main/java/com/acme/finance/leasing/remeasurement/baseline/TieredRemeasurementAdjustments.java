package com.acme.finance.leasing.remeasurement.baseline;

public final class TieredRemeasurementAdjustments {
    private TieredRemeasurementAdjustments() {}

    /** Starts a tiered remeasurement adjustment in status proposed. */
    public static TieredRemeasurementAdjustment newTieredRemeasurementAdjustment(String code, String name) {
        return new TieredRemeasurementAdjustment(
                code,
                name,
                0,
                0,
                "",
                "",
                0.0,
                TieredRemeasurementAdjustmentStatus.PROPOSED);
    }
}
