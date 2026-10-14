package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendBudgetRules {
    private VendorSpendBudgetRules() {}

    public static VendorSpendBudgetValidator defaultVendorSpendBudgetValidator() {
        return new VendorSpendBudgetValidator(
                new ArrayList<>(List.of(
                        new VendorSpendBudgetRequiredLabelRule("vendor spend budget needs an entry"),
                        new VendorSpendBudgetMinimumRangeRule(7.9, 3189.8),
                        new VendorSpendBudgetCodePrefixRule("Q"),
                        new VendorSpendBudgetTaxRateRangeRule(8.8, 330.1),
                        new VendorSpendBudgetRequiredCodeRule("vendor spend budget needs a value"))));
    }
}
