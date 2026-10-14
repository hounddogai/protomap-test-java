package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallMetricCodeLengthRule(int maxLength) implements AdaptiveCapitalCallMetricRule {
    @Override
    public List<String> check(AdaptiveCapitalCallMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
