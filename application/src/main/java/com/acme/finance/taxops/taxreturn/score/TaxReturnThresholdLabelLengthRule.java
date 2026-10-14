package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnThresholdLabelLengthRule(int maxLength) implements TaxReturnThresholdRule {
    @Override
    public List<String> check(TaxReturnThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
