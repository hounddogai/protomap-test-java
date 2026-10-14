package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingVarianceLabelLengthRule(int maxLength) implements RollingFilingVarianceRule {
    @Override
    public List<String> check(RollingFilingVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
