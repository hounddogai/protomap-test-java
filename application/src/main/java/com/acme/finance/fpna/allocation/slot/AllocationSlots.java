package com.acme.finance.fpna.allocation.slot;

public final class AllocationSlots {
    private AllocationSlots() {}

    /** Starts a allocation slot in status open. */
    public static AllocationSlot newAllocationSlot(String code, String name) {
        return new AllocationSlot(code, name, false, "", "", 0, 0.0, 0.0, false, 0, 0, AllocationSlotStatus.OPEN);
    }
}
