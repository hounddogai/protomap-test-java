package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AccrualRuleCodePrefixRule(String prefix) implements AccrualRuleRule {
    @Override
    public List<String> check(AccrualRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
