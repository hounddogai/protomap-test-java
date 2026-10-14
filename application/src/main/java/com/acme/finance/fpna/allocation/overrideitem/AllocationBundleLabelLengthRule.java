package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationBundleLabelLengthRule(int maxLength) implements AllocationBundleRule {
    @Override
    public List<String> check(AllocationBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
