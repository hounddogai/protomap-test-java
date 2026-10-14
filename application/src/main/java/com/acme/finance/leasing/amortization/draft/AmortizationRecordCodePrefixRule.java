package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationRecordCodePrefixRule(String prefix) implements AmortizationRecordRule {
    @Override
    public List<String> check(AmortizationRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
