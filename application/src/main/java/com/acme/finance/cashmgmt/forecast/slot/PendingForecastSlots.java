package com.acme.finance.cashmgmt.forecast.slot;

import java.util.HashMap;

public final class PendingForecastSlots {
    private PendingForecastSlots() {}

    /** Starts a pending forecast slot in status idle. */
    public static PendingForecastSlot newPendingForecastSlot(String code, String label) {
        return new PendingForecastSlot(
                code,
                label,
                0.0,
                new HashMap<>(),
                "",
                0,
                0,
                0,
                "",
                PendingForecastSlotStatus.IDLE);
    }
}
