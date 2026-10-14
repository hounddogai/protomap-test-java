package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientAllocationEstimateLabelLengthRule(int maxLength) implements LenientAllocationEstimateRule {
    @Override
    public List<String> check(LenientAllocationEstimate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
