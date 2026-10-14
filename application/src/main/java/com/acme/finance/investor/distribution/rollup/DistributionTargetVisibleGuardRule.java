package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public record DistributionTargetVisibleGuardRule(int limit) implements DistributionTargetRule {
    @Override
    public List<String> check(DistributionTarget item) {
        if (item.isVisible() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while visible", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
