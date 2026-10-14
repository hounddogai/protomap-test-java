package com.acme.finance.cashmgmt.forecast.slot;

public final class ForecastSlots {
    private ForecastSlots() {}

    /** Starts a forecast slot in status created. */
    public static ForecastSlot newForecastSlot(String code, String label) {
        return new ForecastSlot(code, label, "", 0.0, "", ForecastSlotStatus.CREATED);
    }
}
