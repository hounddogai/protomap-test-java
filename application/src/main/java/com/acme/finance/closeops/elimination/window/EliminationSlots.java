package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;

public final class EliminationSlots {
    private EliminationSlots() {}

    /** Starts a elimination slot in status created. */
    public static EliminationSlot newEliminationSlot(String code, String title) {
        return new EliminationSlot(code, title, new ArrayList<>(), 0.0, 0, EliminationSlotStatus.CREATED);
    }
}
