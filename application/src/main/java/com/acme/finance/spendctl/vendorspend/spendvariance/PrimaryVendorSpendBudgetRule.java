package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

/** A rule a primary vendor spend budget must pass. Check returns its problems, or none. */
public interface PrimaryVendorSpendBudgetRule {
    List<String> check(PrimaryVendorSpendBudget item);
}
