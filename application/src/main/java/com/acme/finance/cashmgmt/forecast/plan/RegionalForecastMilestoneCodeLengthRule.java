package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record RegionalForecastMilestoneCodeLengthRule(int maxLength) implements RegionalForecastMilestoneRule {
    @Override
    public List<String> check(RegionalForecastMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
