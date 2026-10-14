package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallMetricCurrencyLengthRule(int maxLength) implements AdaptiveCapitalCallMetricRule {
    @Override
    public List<String> check(AdaptiveCapitalCallMetric item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
