package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveSchedulePolicyCodePrefixRule(String prefix) implements AdaptiveSchedulePolicyRule {
    @Override
    public List<String> check(AdaptiveSchedulePolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
