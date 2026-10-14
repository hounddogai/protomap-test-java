package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendSnapshotCodePrefixRule(String prefix) implements VendorSpendSnapshotRule {
    @Override
    public List<String> check(VendorSpendSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
