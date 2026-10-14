package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record RenewalForecastBatchSizeRangeRule(int min, int max) implements RenewalForecastRule {
    @Override
    public List<String> check(RenewalForecast item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
