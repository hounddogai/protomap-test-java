package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.List;

public record DistributionScheduleRequiredCodeRule(String message) implements DistributionScheduleRule {
    @Override
    public List<String> check(DistributionSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
