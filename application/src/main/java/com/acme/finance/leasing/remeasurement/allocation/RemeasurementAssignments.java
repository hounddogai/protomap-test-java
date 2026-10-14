package com.acme.finance.leasing.remeasurement.allocation;

public final class RemeasurementAssignments {
    private RemeasurementAssignments() {}

    /** Starts a remeasurement assignment in status proposed. */
    public static RemeasurementAssignment newRemeasurementAssignment(String code, String name) {
        return new RemeasurementAssignment(code, name, "", 0, "", 0.0, RemeasurementAssignmentStatus.PROPOSED);
    }
}
