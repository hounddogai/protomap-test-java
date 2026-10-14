package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionForecastRequiredTitleRule(
        String message) implements ScheduledDistributionForecastRule {
    @Override
    public List<String> check(ScheduledDistributionForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
