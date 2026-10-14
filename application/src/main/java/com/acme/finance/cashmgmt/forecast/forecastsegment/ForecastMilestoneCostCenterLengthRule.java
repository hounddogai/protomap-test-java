package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record ForecastMilestoneCostCenterLengthRule(int maxLength) implements ForecastMilestoneRule {
    @Override
    public List<String> check(ForecastMilestone item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
