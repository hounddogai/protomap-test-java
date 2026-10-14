package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalStatutoryReturnMetricLabelLengthRule(int maxLength) implements GlobalStatutoryReturnMetricRule {
    @Override
    public List<String> check(GlobalStatutoryReturnMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
