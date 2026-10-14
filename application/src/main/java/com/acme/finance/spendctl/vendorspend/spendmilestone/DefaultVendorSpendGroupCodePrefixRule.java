package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultVendorSpendGroupCodePrefixRule(String prefix) implements DefaultVendorSpendGroupRule {
    @Override
    public List<String> check(DefaultVendorSpendGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
