package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundMetricRequiredCodeRule(String message) implements LegacyFundMetricRule {
    @Override
    public List<String> check(LegacyFundMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
