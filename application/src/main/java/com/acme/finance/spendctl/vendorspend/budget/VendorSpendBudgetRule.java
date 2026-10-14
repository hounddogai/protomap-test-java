package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;

/** A rule a vendor spend budget must pass. Check returns its problems, or none. */
public interface VendorSpendBudgetRule {
    List<String> check(VendorSpendBudget item);
}
