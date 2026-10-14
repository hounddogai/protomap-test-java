package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record RenewalForecastRequiredLabelRule(String message) implements RenewalForecastRule {
    @Override
    public List<String> check(RenewalForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
