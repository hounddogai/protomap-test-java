package com.acme.finance.regreport.statutoryreturn.estimate;

public final class DefaultStatutoryReturnSlots {
    private DefaultStatutoryReturnSlots() {}

    /** Starts a default statutory return slot in status idle. */
    public static DefaultStatutoryReturnSlot newDefaultStatutoryReturnSlot(String code, String label) {
        return new DefaultStatutoryReturnSlot(
                code,
                label,
                0.0,
                0,
                0,
                0.0,
                0.0,
                0.0,
                0.0,
                DefaultStatutoryReturnSlotStatus.IDLE);
    }
}
