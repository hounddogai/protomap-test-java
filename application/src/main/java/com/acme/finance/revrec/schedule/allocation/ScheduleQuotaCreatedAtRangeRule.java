package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleQuotaCreatedAtRangeRule(int min, int max) implements ScheduleQuotaRule {
    @Override
    public List<String> check(ScheduleQuota item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
