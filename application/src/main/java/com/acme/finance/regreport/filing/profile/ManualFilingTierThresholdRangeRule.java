package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierThresholdRangeRule(double min, double max) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
