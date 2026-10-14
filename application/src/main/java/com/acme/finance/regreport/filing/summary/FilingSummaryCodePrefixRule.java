package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingSummaryCodePrefixRule(String prefix) implements FilingSummaryRule {
    @Override
    public List<String> check(FilingSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
