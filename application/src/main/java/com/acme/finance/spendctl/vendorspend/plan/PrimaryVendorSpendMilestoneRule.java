package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;

/** A rule a primary vendor spend milestone must pass. Check returns its problems, or none. */
public interface PrimaryVendorSpendMilestoneRule {
    List<String> check(PrimaryVendorSpendMilestone item);
}
