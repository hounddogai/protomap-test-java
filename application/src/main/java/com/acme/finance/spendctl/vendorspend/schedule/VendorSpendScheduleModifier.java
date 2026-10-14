package com.acme.finance.spendctl.vendorspend.schedule;

/** One step of the vendor spend schedule calculation. */
public interface VendorSpendScheduleModifier {
    String describe();

    double adjust(VendorSpendSchedule item, double value);
}
