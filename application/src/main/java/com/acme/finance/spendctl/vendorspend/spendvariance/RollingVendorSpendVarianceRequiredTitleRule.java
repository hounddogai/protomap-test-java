package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendVarianceRequiredTitleRule(String message) implements RollingVendorSpendVarianceRule {
    @Override
    public List<String> check(RollingVendorSpendVariance item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
