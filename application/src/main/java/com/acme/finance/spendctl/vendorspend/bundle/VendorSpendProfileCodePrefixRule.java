package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendProfileCodePrefixRule(String prefix) implements VendorSpendProfileRule {
    @Override
    public List<String> check(VendorSpendProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
