package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

/** A rule a vendor spend milestone must pass. Check returns its problems, or none. */
public interface VendorSpendMilestoneRule {
    List<String> check(VendorSpendMilestone item);
}
