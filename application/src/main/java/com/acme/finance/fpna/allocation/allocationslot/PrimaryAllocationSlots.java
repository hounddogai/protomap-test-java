package com.acme.finance.fpna.allocation.allocationslot;

public final class PrimaryAllocationSlots {
    private PrimaryAllocationSlots() {}

    /** Starts a primary allocation slot in status proposed. */
    public static PrimaryAllocationSlot newPrimaryAllocationSlot(String code, String title) {
        return new PrimaryAllocationSlot(
                code,
                title,
                0,
                0.0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                PrimaryAllocationSlotStatus.PROPOSED);
    }
}
