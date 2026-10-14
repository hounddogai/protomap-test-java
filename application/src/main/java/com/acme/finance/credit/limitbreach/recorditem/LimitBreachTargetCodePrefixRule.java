package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LimitBreachTargetCodePrefixRule(String prefix) implements LimitBreachTargetRule {
    @Override
    public List<String> check(LimitBreachTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
