package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendTierCodePrefixRule(String prefix) implements VendorSpendTierRule {
    @Override
    public List<String> check(VendorSpendTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
