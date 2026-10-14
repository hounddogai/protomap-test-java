package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduleTemplateCodePrefixRule(String prefix) implements ScheduleTemplateRule {
    @Override
    public List<String> check(ScheduleTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
