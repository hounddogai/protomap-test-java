package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;

/** A rule a vendor spend plan must pass. Check returns its problems, or none. */
public interface VendorSpendPlanRule {
    List<String> check(VendorSpendPlan item);
}
