package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceCodeLengthRule(int maxLength) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
