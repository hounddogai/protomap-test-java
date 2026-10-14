package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingDistributionVarianceLabelLengthRule(int maxLength) implements RollingDistributionVarianceRule {
    @Override
    public List<String> check(RollingDistributionVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
