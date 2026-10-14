package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendRequestCodePrefixRule(String prefix) implements VendorSpendRequestRule {
    @Override
    public List<String> check(VendorSpendRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
