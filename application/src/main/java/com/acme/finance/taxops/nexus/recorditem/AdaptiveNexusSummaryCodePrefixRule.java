package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveNexusSummaryCodePrefixRule(String prefix) implements AdaptiveNexusSummaryRule {
    @Override
    public List<String> check(AdaptiveNexusSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
