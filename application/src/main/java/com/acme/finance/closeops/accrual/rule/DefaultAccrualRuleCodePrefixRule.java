package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultAccrualRuleCodePrefixRule(String prefix) implements DefaultAccrualRuleRule {
    @Override
    public List<String> check(DefaultAccrualRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
