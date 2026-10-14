package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledVarianceThresholdDescriptionLengthRule(int maxLength) implements ScheduledVarianceThresholdRule {
    @Override
    public List<String> check(ScheduledVarianceThreshold item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
