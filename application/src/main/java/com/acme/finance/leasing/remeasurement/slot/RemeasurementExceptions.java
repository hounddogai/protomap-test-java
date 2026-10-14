package com.acme.finance.leasing.remeasurement.slot;

public final class RemeasurementExceptions {
    private RemeasurementExceptions() {}

    /** Starts a remeasurement exception in status open. */
    public static RemeasurementException newRemeasurementException(String code, String name) {
        return new RemeasurementException(
                code,
                name,
                0,
                "",
                "",
                false,
                "",
                0.0,
                "",
                0.0,
                "",
                RemeasurementExceptionStatus.OPEN);
    }
}
