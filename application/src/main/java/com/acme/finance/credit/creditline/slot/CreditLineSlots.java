package com.acme.finance.credit.creditline.slot;

public final class CreditLineSlots {
    private CreditLineSlots() {}

    /** Starts a credit line slot in status requested. */
    public static CreditLineSlot newCreditLineSlot(String code, String title) {
        return new CreditLineSlot(code, title, 0.0, 0.0, 0, false, "", CreditLineSlotStatus.REQUESTED);
    }
}
