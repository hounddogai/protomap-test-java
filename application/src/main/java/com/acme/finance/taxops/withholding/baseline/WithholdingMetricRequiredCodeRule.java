package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record WithholdingMetricRequiredCodeRule(String message) implements WithholdingMetricRule {
    @Override
    public List<String> check(WithholdingMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
