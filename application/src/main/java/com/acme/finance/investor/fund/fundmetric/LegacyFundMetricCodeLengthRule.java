package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundMetricCodeLengthRule(int maxLength) implements LegacyFundMetricRule {
    @Override
    public List<String> check(LegacyFundMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
