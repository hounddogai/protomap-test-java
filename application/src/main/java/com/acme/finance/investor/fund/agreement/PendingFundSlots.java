package com.acme.finance.investor.fund.agreement;

import java.util.HashMap;

public final class PendingFundSlots {
    private PendingFundSlots() {}

    /** Starts a pending fund slot in status new. */
    public static PendingFundSlot newPendingFundSlot(String code, String name) {
        return new PendingFundSlot(code, name, 0.0, new HashMap<>(), "", "", 0, "", PendingFundSlotStatus.NEW);
    }
}
