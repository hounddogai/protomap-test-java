package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LimitBreachBatchCodePrefixRule(String prefix) implements LimitBreachBatchRule {
    @Override
    public List<String> check(LimitBreachBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
