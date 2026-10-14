package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalScheduleBatchCodePrefixRule(String prefix) implements SeasonalScheduleBatchRule {
    @Override
    public List<String> check(SeasonalScheduleBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
