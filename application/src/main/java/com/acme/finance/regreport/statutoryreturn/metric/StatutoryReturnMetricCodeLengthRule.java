package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMetricCodeLengthRule(int maxLength) implements StatutoryReturnMetricRule {
    @Override
    public List<String> check(StatutoryReturnMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
