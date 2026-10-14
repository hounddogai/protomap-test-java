package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictForecastMetricInvoiceRefLengthRule(int maxLength) implements StrictForecastMetricRule {
    @Override
    public List<String> check(StrictForecastMetric item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
