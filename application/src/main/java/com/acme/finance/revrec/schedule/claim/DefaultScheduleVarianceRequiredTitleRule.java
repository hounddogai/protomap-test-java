package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultScheduleVarianceRequiredTitleRule(String message) implements DefaultScheduleVarianceRule {
    @Override
    public List<String> check(DefaultScheduleVariance item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
