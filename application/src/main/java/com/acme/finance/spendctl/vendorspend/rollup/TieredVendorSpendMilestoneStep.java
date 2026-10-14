package com.acme.finance.spendctl.vendorspend.rollup;

/** One step of the tiered vendor spend milestone calculation. */
public interface TieredVendorSpendMilestoneStep {
    String describe();

    double adjust(TieredVendorSpendMilestone item, double value);
}
