package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyAmortizationRecordCodePrefixRule(String prefix) implements LegacyAmortizationRecordRule {
    @Override
    public List<String> check(LegacyAmortizationRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
