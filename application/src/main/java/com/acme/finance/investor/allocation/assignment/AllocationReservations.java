package com.acme.finance.investor.allocation.assignment;

public final class AllocationReservations {
    private AllocationReservations() {}

    /** Starts a allocation reservation in status requested. */
    public static AllocationReservation newAllocationReservation(String code, String title) {
        return new AllocationReservation(code, title, 0.0, "", 0.0, "", "", 0.0, AllocationReservationStatus.REQUESTED);
    }
}
