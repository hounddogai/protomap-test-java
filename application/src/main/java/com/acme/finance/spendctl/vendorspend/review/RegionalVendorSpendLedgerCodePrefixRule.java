package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalVendorSpendLedgerCodePrefixRule(String prefix) implements RegionalVendorSpendLedgerRule {
    @Override
    public List<String> check(RegionalVendorSpendLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
