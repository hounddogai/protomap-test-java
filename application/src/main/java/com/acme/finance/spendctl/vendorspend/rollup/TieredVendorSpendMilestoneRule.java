package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;

/** A rule a tiered vendor spend milestone must pass. Check returns its problems, or none. */
public interface TieredVendorSpendMilestoneRule {
    List<String> check(TieredVendorSpendMilestone item);
}
