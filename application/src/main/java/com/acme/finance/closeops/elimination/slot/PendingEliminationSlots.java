package com.acme.finance.closeops.elimination.slot;

public final class PendingEliminationSlots {
    private PendingEliminationSlots() {}

    /** Starts a pending elimination slot in status requested. */
    public static PendingEliminationSlot newPendingEliminationSlot(String code, String label) {
        return new PendingEliminationSlot(
                code,
                label,
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                "",
                PendingEliminationSlotStatus.REQUESTED);
    }
}
