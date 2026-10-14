package com.acme.finance.closeops.accrual.slot;

public final class GlobalAccrualSlots {
    private GlobalAccrualSlots() {}

    /** Starts a global accrual slot in status new. */
    public static GlobalAccrualSlot newGlobalAccrualSlot(String code, String title) {
        return new GlobalAccrualSlot(code, title, 0.0, 0, "", GlobalAccrualSlotStatus.NEW);
    }
}
