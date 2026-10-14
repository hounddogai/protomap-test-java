package com.acme.finance.leasing.remeasurement.mapping;

public final class RollingRemeasurementMappings {
    private RollingRemeasurementMappings() {}

    /** Starts a rolling remeasurement mapping in status requested. */
    public static RollingRemeasurementMapping newRollingRemeasurementMapping(String code, String name) {
        return new RollingRemeasurementMapping(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                0,
                RollingRemeasurementMappingStatus.REQUESTED);
    }
}
