package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyVendorSpendRecordCodePrefixRule(String prefix) implements LegacyVendorSpendRecordRule {
    @Override
    public List<String> check(LegacyVendorSpendRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
