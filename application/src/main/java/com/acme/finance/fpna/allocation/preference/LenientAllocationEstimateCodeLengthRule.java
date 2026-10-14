package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientAllocationEstimateCodeLengthRule(int maxLength) implements LenientAllocationEstimateRule {
    @Override
    public List<String> check(LenientAllocationEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
