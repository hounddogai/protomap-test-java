package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleQuotaNameLengthRule(int maxLength) implements ScheduleQuotaRule {
    @Override
    public List<String> check(ScheduleQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
