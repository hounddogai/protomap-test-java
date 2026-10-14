package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseMetricRequiredCodeRule(String message) implements ScheduledRightOfUseMetricRule {
    @Override
    public List<String> check(ScheduledRightOfUseMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
