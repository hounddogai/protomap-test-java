package com.acme.finance.revrec.schedule.claim;

public final class RegionalScheduleItems {
    private RegionalScheduleItems() {}

    /** Starts a regional schedule item in status planned. */
    public static RegionalScheduleItem newRegionalScheduleItem(String code, String label) {
        return new RegionalScheduleItem(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                "",
                0,
                0.0,
                0,
                RegionalScheduleItemStatus.PLANNED);
    }
}
