package com.acme.finance.taxops.taxlot.exception;

import java.util.HashMap;

public final class TaxLotSlots {
    private TaxLotSlots() {}

    /** Starts a tax lot slot in status draft. */
    public static TaxLotSlot newTaxLotSlot(String code, String title) {
        return new TaxLotSlot(code, title, 0, "", 0.0, 0.0, 0.0, 0, new HashMap<>(), 0, 0, TaxLotSlotStatus.DRAFT);
    }
}
