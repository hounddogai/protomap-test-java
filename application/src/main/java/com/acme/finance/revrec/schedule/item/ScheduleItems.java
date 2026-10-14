package com.acme.finance.revrec.schedule.item;

public final class ScheduleItems {
    private ScheduleItems() {}

    /** Starts a schedule item in status planned. */
    public static ScheduleItem newScheduleItem(String code, String title) {
        return new ScheduleItem(code, title, 0, 0, 0, ScheduleItemStatus.PLANNED);
    }
}
