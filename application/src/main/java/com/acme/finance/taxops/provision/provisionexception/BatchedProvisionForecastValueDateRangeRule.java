package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record BatchedProvisionForecastValueDateRangeRule(int min, int max) implements BatchedProvisionForecastRule {
    @Override
    public List<String> check(BatchedProvisionForecast item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
