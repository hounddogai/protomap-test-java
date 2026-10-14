package com.acme.finance.spendctl.vendorspend.audit;

/** One step of the manual vendor spend schedule calculation. */
public interface ManualVendorSpendScheduleModifier {
    String describe();

    double adjust(ManualVendorSpendSchedule item, double value);
}
