package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledRightOfUseMetricCodePrefixRule(String prefix) implements ScheduledRightOfUseMetricRule {
    @Override
    public List<String> check(ScheduledRightOfUseMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
