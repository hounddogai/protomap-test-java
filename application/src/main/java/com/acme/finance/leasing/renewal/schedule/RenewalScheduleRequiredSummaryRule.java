package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalScheduleRequiredSummaryRule(String message) implements RenewalScheduleRule {
    @Override
    public List<String> check(RenewalSchedule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
