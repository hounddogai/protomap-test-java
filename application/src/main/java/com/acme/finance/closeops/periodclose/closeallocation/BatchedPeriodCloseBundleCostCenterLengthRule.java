package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseBundleCostCenterLengthRule(int maxLength) implements BatchedPeriodCloseBundleRule {
    @Override
    public List<String> check(BatchedPeriodCloseBundle item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
