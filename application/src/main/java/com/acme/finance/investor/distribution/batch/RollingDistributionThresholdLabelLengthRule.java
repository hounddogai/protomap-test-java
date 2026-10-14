package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionThresholdLabelLengthRule(int maxLength) implements RollingDistributionThresholdRule {
    @Override
    public List<String> check(RollingDistributionThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
