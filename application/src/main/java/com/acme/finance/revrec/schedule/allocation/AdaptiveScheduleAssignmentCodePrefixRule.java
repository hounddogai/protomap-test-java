package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveScheduleAssignmentCodePrefixRule(String prefix) implements AdaptiveScheduleAssignmentRule {
    @Override
    public List<String> check(AdaptiveScheduleAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
