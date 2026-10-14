package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedSchedulePlanCodePrefixRule(String prefix) implements WeightedSchedulePlanRule {
    @Override
    public List<String> check(WeightedSchedulePlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
