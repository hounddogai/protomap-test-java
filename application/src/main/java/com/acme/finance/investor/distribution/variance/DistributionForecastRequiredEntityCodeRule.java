package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionForecastRequiredEntityCodeRule(String message) implements DistributionForecastRule {
    @Override
    public List<String> check(DistributionForecast item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
