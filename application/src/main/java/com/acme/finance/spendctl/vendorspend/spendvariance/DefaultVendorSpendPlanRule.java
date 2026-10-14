package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

/** A rule a default vendor spend plan must pass. Check returns its problems, or none. */
public interface DefaultVendorSpendPlanRule {
    List<String> check(DefaultVendorSpendPlan item);
}
