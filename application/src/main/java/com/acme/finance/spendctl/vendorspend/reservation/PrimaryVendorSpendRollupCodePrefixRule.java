package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryVendorSpendRollupCodePrefixRule(String prefix) implements PrimaryVendorSpendRollupRule {
    @Override
    public List<String> check(PrimaryVendorSpendRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
