package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;

/** A rule a lenient vendor spend milestone must pass. Check returns its problems, or none. */
public interface LenientVendorSpendMilestoneRule {
    List<String> check(LenientVendorSpendMilestone item);
}
