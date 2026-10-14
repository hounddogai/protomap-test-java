package com.acme.finance.spendctl.vendorspend.schedule;

public final class VendorSpendSchedules {
    private VendorSpendSchedules() {}

    /** Starts a vendor spend schedule in status new. */
    public static VendorSpendSchedule newVendorSpendSchedule(String code, String name) {
        return new VendorSpendSchedule(code, name, 0.0, 0.0, 0.0, 0.0, 0, "", false, "", VendorSpendScheduleStatus.NEW);
    }
}
