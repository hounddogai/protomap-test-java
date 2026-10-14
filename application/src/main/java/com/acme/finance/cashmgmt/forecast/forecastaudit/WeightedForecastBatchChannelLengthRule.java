package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastBatchChannelLengthRule(int maxLength) implements WeightedForecastBatchRule {
    @Override
    public List<String> check(WeightedForecastBatch item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
