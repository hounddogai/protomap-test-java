package com.acme.finance.credit.creditline.quota;

public final class PendingCreditLineSlots {
    private PendingCreditLineSlots() {}

    /** Starts a pending credit line slot in status planned. */
    public static PendingCreditLineSlot newPendingCreditLineSlot(String code, String title) {
        return new PendingCreditLineSlot(code, title, 0.0, "", 0, 0, PendingCreditLineSlotStatus.PLANNED);
    }
}
