package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendBudgetRequiredLabelRule(String message) implements VendorSpendBudgetRule {
    @Override
    public List<String> check(VendorSpendBudget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
