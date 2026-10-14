package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RightOfUseScheduleCodePrefixRule(String prefix) implements RightOfUseScheduleRule {
    @Override
    public List<String> check(RightOfUseSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
