package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualLimitBreachGroupCodePrefixRule(String prefix) implements ManualLimitBreachGroupRule {
    @Override
    public List<String> check(ManualLimitBreachGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
