package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseMetricLabelLengthRule(int maxLength) implements RightOfUseMetricRule {
    @Override
    public List<String> check(RightOfUseMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
