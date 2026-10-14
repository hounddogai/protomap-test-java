package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationVarianceLabelLengthRule(int maxLength) implements ConsolidationVarianceRule {
    @Override
    public List<String> check(ConsolidationVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
