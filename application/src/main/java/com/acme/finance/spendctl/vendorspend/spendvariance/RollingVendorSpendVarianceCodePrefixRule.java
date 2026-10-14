package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingVendorSpendVarianceCodePrefixRule(String prefix) implements RollingVendorSpendVarianceRule {
    @Override
    public List<String> check(RollingVendorSpendVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
