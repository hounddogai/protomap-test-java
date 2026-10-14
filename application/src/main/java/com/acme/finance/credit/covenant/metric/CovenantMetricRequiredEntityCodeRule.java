package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantMetricRequiredEntityCodeRule(String message) implements CovenantMetricRule {
    @Override
    public List<String> check(CovenantMetric item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
