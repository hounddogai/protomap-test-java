package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedLimitBreachTemplateCodePrefixRule(String prefix) implements CappedLimitBreachTemplateRule {
    @Override
    public List<String> check(CappedLimitBreachTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
