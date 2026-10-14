package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseBundleLabelLengthRule(int maxLength) implements BatchedPeriodCloseBundleRule {
    @Override
    public List<String> check(BatchedPeriodCloseBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
