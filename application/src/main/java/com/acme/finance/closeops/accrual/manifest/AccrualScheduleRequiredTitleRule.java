package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualScheduleRequiredTitleRule(String message) implements AccrualScheduleRule {
    @Override
    public List<String> check(AccrualSchedule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
