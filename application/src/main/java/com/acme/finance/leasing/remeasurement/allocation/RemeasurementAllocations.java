package com.acme.finance.leasing.remeasurement.allocation;

public final class RemeasurementAllocations {
    private RemeasurementAllocations() {}

    /** Starts a remeasurement allocation in status idle. */
    public static RemeasurementAllocation newRemeasurementAllocation(String code, String name) {
        return new RemeasurementAllocation(code, name, "", "", 0, 0, 0, 0, 0, "", RemeasurementAllocationStatus.IDLE);
    }
}
