package com.acme.finance.spendctl.vendorspend.request;

public final class SeasonalVendorSpendSchedules {
    private SeasonalVendorSpendSchedules() {}

    /** Starts a seasonal vendor spend schedule in status new. */
    public static SeasonalVendorSpendSchedule newSeasonalVendorSpendSchedule(String code, String name) {
        return new SeasonalVendorSpendSchedule(code, name, "", "", 0.0, 0.0, SeasonalVendorSpendScheduleStatus.NEW);
    }
}
