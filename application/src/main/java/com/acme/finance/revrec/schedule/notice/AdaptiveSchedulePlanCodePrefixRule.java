package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveSchedulePlanCodePrefixRule(String prefix) implements AdaptiveSchedulePlanRule {
    @Override
    public List<String> check(AdaptiveSchedulePlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
