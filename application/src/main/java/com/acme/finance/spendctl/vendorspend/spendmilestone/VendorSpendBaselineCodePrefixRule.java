package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendBaselineCodePrefixRule(String prefix) implements VendorSpendBaselineRule {
    @Override
    public List<String> check(VendorSpendBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
