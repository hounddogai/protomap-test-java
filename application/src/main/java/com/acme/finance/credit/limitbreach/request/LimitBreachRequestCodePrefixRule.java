package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LimitBreachRequestCodePrefixRule(String prefix) implements LimitBreachRequestRule {
    @Override
    public List<String> check(LimitBreachRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
