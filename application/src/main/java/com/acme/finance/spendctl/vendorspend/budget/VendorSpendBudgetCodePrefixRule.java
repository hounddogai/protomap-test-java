package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendBudgetCodePrefixRule(String prefix) implements VendorSpendBudgetRule {
    @Override
    public List<String> check(VendorSpendBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
