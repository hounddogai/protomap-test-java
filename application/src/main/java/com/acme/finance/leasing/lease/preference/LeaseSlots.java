package com.acme.finance.leasing.lease.preference;

public final class LeaseSlots {
    private LeaseSlots() {}

    /** Starts a lease slot in status requested. */
    public static LeaseSlot newLeaseSlot(String code, String label) {
        return new LeaseSlot(code, label, false, 0, 0.0, "", "", "", 0.0, 0, LeaseSlotStatus.REQUESTED);
    }
}
