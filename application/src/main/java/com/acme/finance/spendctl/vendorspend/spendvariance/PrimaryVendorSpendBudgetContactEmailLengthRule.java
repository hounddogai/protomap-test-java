package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendBudgetContactEmailLengthRule(int maxLength) implements PrimaryVendorSpendBudgetRule {
    @Override
    public List<String> check(PrimaryVendorSpendBudget item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
