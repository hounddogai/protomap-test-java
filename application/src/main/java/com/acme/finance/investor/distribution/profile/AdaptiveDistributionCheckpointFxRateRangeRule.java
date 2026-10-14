package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDistributionCheckpointFxRateRangeRule(
        double min,
        double max) implements AdaptiveDistributionCheckpointRule {
    @Override
    public List<String> check(AdaptiveDistributionCheckpoint item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
