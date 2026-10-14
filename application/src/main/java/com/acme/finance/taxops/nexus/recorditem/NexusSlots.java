package com.acme.finance.taxops.nexus.recorditem;

public final class NexusSlots {
    private NexusSlots() {}

    /** Starts a nexus slot in status created. */
    public static NexusSlot newNexusSlot(String code, String title) {
        return new NexusSlot(code, title, 0.0, 0, "", "", 0, NexusSlotStatus.CREATED);
    }
}
