package com.acme.finance.spendctl.vendorspend.variance;

/** One step of the vendor spend milestone calculation. */
public interface VendorSpendMilestoneAdjuster {
    String describe();

    double adjust(VendorSpendMilestone item, double value);
}
