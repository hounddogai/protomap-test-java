package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseRecordCodePrefixRule(String prefix) implements PeriodCloseRecordRule {
    @Override
    public List<String> check(PeriodCloseRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
