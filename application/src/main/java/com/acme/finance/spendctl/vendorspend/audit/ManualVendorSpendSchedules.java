package com.acme.finance.spendctl.vendorspend.audit;

public final class ManualVendorSpendSchedules {
    private ManualVendorSpendSchedules() {}

    /** Starts a manual vendor spend schedule in status new. */
    public static ManualVendorSpendSchedule newManualVendorSpendSchedule(String code, String title) {
        return new ManualVendorSpendSchedule(code, title, 0.0, false, "", "", 0.0, ManualVendorSpendScheduleStatus.NEW);
    }
}
