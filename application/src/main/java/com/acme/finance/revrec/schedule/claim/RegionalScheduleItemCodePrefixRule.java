package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalScheduleItemCodePrefixRule(String prefix) implements RegionalScheduleItemRule {
    @Override
    public List<String> check(RegionalScheduleItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
