package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationBundleLabelLengthRule(int maxLength) implements SeasonalAllocationBundleRule {
    @Override
    public List<String> check(SeasonalAllocationBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
