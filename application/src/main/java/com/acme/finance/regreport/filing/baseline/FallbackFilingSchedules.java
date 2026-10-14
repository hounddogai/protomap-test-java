package com.acme.finance.regreport.filing.baseline;

public final class FallbackFilingSchedules {
    private FallbackFilingSchedules() {}

    /** Starts a fallback filing schedule in status planned. */
    public static FallbackFilingSchedule newFallbackFilingSchedule(String code, String name) {
        return new FallbackFilingSchedule(code, name, "", 0, 0, false, FallbackFilingScheduleStatus.PLANNED);
    }
}
