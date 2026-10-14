package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleQuotaRequiredCodeRule(String message) implements ScheduleQuotaRule {
    @Override
    public List<String> check(ScheduleQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
