package com.acme.finance.closeops.accrual.quota;

public final class AccrualSlots {
    private AccrualSlots() {}

    /** Starts a accrual slot in status open. */
    public static AccrualSlot newAccrualSlot(String code, String name) {
        return new AccrualSlot(code, name, 0.0, 0, "", "", AccrualSlotStatus.OPEN);
    }
}
