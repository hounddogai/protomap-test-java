package com.acme.finance.spendctl.vendorspend.window;

/** One step of the batched vendor spend schedule calculation. */
public interface BatchedVendorSpendScheduleFactor {
    String describe();

    double adjust(BatchedVendorSpendSchedule item, double value);
}
