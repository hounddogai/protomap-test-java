package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleClaimCodePrefixRule(String prefix) implements ScheduleClaimRule {
    @Override
    public List<String> check(ScheduleClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
