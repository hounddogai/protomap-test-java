package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMetricRequiredCodeRule(String message) implements TaxLotMetricRule {
    @Override
    public List<String> check(TaxLotMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
