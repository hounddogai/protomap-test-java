package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.List;

/** A rule a regional vendor spend milestone must pass. Check returns its problems, or none. */
public interface RegionalVendorSpendMilestoneRule {
    List<String> check(RegionalVendorSpendMilestone item);
}
