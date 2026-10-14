package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceLocaleLengthRule(int maxLength) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
