package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationRuleCodePrefixRule(String prefix) implements AmortizationRuleRule {
    @Override
    public List<String> check(AmortizationRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
