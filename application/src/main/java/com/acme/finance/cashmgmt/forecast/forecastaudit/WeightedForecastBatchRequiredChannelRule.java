package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastBatchRequiredChannelRule(String message) implements WeightedForecastBatchRule {
    @Override
    public List<String> check(WeightedForecastBatch item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
