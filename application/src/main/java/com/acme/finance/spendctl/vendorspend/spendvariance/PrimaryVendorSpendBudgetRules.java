package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVendorSpendBudgetRules {
    private PrimaryVendorSpendBudgetRules() {}

    public static PrimaryVendorSpendBudgetValidator defaultPrimaryVendorSpendBudgetValidator() {
        return new PrimaryVendorSpendBudgetValidator(
                new ArrayList<>(List.of(
                        new PrimaryVendorSpendBudgetContactEmailLengthRule(3600),
                        new PrimaryVendorSpendBudgetInterestRateRangeRule(8.2, 3057.0),
                        new PrimaryVendorSpendBudgetNameLengthRule(86400))));
    }
}
