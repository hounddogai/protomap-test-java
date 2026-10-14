package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionCheckpointCodePrefixRule(String prefix) implements CashPositionCheckpointRule {
    @Override
    public List<String> check(CashPositionCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
