package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedScheduleGroupCodePrefixRule(String prefix) implements CappedScheduleGroupRule {
    @Override
    public List<String> check(CappedScheduleGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
