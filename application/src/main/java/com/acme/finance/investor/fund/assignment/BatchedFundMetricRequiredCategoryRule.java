package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedFundMetricRequiredCategoryRule(String message) implements BatchedFundMetricRule {
    @Override
    public List<String> check(BatchedFundMetric item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
