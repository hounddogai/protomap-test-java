package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingForecastVersionRangeRule(int min, int max) implements PendingFilingForecastRule {
    @Override
    public List<String> check(PendingFilingForecast item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
