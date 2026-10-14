package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendGroupCodePrefixRule(String prefix) implements VendorSpendGroupRule {
    @Override
    public List<String> check(VendorSpendGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
