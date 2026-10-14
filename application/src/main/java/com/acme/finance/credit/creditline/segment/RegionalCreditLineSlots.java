package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;

public final class RegionalCreditLineSlots {
    private RegionalCreditLineSlots() {}

    /** Starts a regional credit line slot in status new. */
    public static RegionalCreditLineSlot newRegionalCreditLineSlot(String code, String label) {
        return new RegionalCreditLineSlot(
                code,
                label,
                0.0,
                0,
                "",
                "",
                0,
                0,
                0,
                new ArrayList<>(),
                RegionalCreditLineSlotStatus.NEW);
    }
}
