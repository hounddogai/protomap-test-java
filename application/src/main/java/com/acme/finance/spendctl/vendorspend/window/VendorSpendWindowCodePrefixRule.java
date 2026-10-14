package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendWindowCodePrefixRule(String prefix) implements VendorSpendWindowRule {
    @Override
    public List<String> check(VendorSpendWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
