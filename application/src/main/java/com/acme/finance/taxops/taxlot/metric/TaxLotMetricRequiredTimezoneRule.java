package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMetricRequiredTimezoneRule(String message) implements TaxLotMetricRule {
    @Override
    public List<String> check(TaxLotMetric item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
