package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalVendorSpendThresholdCodePrefixRule(String prefix) implements GlobalVendorSpendThresholdRule {
    @Override
    public List<String> check(GlobalVendorSpendThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
