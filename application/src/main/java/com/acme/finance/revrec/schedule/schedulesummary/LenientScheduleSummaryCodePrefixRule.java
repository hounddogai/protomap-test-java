package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientScheduleSummaryCodePrefixRule(String prefix) implements LenientScheduleSummaryRule {
    @Override
    public List<String> check(LenientScheduleSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
