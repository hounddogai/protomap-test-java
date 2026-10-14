package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedFundMetricCodeLengthRule(int maxLength) implements BatchedFundMetricRule {
    @Override
    public List<String> check(BatchedFundMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
