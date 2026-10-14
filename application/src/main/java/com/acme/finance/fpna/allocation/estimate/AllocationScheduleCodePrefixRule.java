package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationScheduleCodePrefixRule(String prefix) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
