package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceThresholdNameLengthRule(int maxLength) implements PrimaryVarianceThresholdRule {
    @Override
    public List<String> check(PrimaryVarianceThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
