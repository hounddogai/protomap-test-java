package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record StrictVarianceThresholdActiveGuardRule(double limit) implements StrictVarianceThresholdRule {
    @Override
    public List<String> check(StrictVarianceThreshold item) {
        if (item.isActive() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while active", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
