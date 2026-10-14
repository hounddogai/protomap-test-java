package com.acme.finance.revrec.standaloneprice.window;

public final class StandalonePriceSchedules {
    private StandalonePriceSchedules() {}

    /** Starts a standalone price schedule in status created. */
    public static StandalonePriceSchedule newStandalonePriceSchedule(String code, String title) {
        return new StandalonePriceSchedule(code, title, "", false, 0, 0.0, StandalonePriceScheduleStatus.CREATED);
    }
}
