package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseMetricNameLengthRule(int maxLength) implements ScheduledRightOfUseMetricRule {
    @Override
    public List<String> check(ScheduledRightOfUseMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
