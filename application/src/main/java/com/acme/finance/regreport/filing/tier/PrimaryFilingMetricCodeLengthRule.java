package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingMetricCodeLengthRule(int maxLength) implements PrimaryFilingMetricRule {
    @Override
    public List<String> check(PrimaryFilingMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
