package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class WeightedNavThresholdRules {
    private WeightedNavThresholdRules() {}

    public static WeightedNavThresholdValidator defaultWeightedNavThresholdValidator() {
        return new WeightedNavThresholdValidator(
                new ArrayList<>(List.of(
                        new WeightedNavThresholdSequenceRangeRule(80, 1000),
                        new WeightedNavThresholdRequiredNameRule("weighted nav threshold needs this field"),
                        new WeightedNavThresholdTitleLengthRule(1000))));
    }
}
