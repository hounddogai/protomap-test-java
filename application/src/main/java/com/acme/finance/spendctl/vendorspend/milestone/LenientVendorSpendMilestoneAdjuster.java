package com.acme.finance.spendctl.vendorspend.milestone;

/** One step of the lenient vendor spend milestone calculation. */
public interface LenientVendorSpendMilestoneAdjuster {
    String describe();

    double adjust(LenientVendorSpendMilestone item, double value);
}
