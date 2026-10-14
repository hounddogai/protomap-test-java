package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMetricRequiredCodeRule(String message) implements CreditLineMetricRule {
    @Override
    public List<String> check(CreditLineMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
