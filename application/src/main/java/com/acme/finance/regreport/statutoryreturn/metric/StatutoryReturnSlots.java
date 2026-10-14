package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.HashMap;

public final class StatutoryReturnSlots {
    private StatutoryReturnSlots() {}

    /** Starts a statutory return slot in status new. */
    public static StatutoryReturnSlot newStatutoryReturnSlot(String code, String label) {
        return new StatutoryReturnSlot(
                code,
                label,
                "",
                "",
                false,
                "",
                0,
                new HashMap<>(),
                0,
                StatutoryReturnSlotStatus.NEW);
    }
}
