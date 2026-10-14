package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationSummaryCodePrefixRule(String prefix) implements AmortizationSummaryRule {
    @Override
    public List<String> check(AmortizationSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
