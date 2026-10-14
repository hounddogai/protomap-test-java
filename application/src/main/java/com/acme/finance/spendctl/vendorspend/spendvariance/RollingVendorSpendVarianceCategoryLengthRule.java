package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendVarianceCategoryLengthRule(int maxLength) implements RollingVendorSpendVarianceRule {
    @Override
    public List<String> check(RollingVendorSpendVariance item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
