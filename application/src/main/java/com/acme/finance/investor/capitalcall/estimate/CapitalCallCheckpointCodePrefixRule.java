package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallCheckpointCodePrefixRule(String prefix) implements CapitalCallCheckpointRule {
    @Override
    public List<String> check(CapitalCallCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
