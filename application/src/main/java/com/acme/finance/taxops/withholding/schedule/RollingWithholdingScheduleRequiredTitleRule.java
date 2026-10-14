package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record RollingWithholdingScheduleRequiredTitleRule(String message) implements RollingWithholdingScheduleRule {
    @Override
    public List<String> check(RollingWithholdingSchedule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
