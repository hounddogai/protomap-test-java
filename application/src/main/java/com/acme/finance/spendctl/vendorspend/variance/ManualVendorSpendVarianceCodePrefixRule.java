package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualVendorSpendVarianceCodePrefixRule(String prefix) implements ManualVendorSpendVarianceRule {
    @Override
    public List<String> check(ManualVendorSpendVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
