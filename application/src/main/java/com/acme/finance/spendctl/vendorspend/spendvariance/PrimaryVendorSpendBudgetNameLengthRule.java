package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendBudgetNameLengthRule(int maxLength) implements PrimaryVendorSpendBudgetRule {
    @Override
    public List<String> check(PrimaryVendorSpendBudget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
