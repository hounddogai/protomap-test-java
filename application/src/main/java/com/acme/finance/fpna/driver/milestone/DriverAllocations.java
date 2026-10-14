package com.acme.finance.fpna.driver.milestone;

public final class DriverAllocations {
    private DriverAllocations() {}

    /** Starts a driver allocation in status idle. */
    public static DriverAllocation newDriverAllocation(String code, String name) {
        return new DriverAllocation(code, name, 0.0, "", 0.0, 0.0, DriverAllocationStatus.IDLE);
    }
}
