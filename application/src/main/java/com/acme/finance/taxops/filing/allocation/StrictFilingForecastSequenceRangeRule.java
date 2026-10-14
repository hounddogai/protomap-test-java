package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingForecastSequenceRangeRule(int min, int max) implements StrictFilingForecastRule {
    @Override
    public List<String> check(StrictFilingForecast item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
