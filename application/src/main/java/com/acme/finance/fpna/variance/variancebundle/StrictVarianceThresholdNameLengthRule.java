package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record StrictVarianceThresholdNameLengthRule(int maxLength) implements StrictVarianceThresholdRule {
    @Override
    public List<String> check(StrictVarianceThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
