package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionForecastRequiredCodeRule(String message) implements RegionalDistributionForecastRule {
    @Override
    public List<String> check(RegionalDistributionForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
