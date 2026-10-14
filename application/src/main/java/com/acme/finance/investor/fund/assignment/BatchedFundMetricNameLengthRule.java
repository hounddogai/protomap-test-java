package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedFundMetricNameLengthRule(int maxLength) implements BatchedFundMetricRule {
    @Override
    public List<String> check(BatchedFundMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
