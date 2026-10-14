package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalPeriodCloseRecordCodePrefixRule(String prefix) implements SeasonalPeriodCloseRecordRule {
    @Override
    public List<String> check(SeasonalPeriodCloseRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
