package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LimitBreachProfileCodePrefixRule(String prefix) implements LimitBreachProfileRule {
    @Override
    public List<String> check(LimitBreachProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
