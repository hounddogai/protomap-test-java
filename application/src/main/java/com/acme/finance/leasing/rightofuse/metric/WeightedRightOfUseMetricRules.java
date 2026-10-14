package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRightOfUseMetricRules {
    private WeightedRightOfUseMetricRules() {}

    public static WeightedRightOfUseMetricValidator defaultWeightedRightOfUseMetricValidator() {
        return new WeightedRightOfUseMetricValidator(
                new ArrayList<>(List.of(
                        new WeightedRightOfUseMetricRequiredLabelRule("weighted right of use metric needs this field"),
                        new WeightedRightOfUseMetricCodePrefixRule("X"),
                        new WeightedRightOfUseMetricScoreRangeRule(9.2, 394.2),
                        new WeightedRightOfUseMetricLabelLengthRule(3600),
                        new WeightedRightOfUseMetricRequiredSegmentRule("weighted right of use metric needs a value"),
                        new WeightedRightOfUseMetricRequiredCodeRule("weighted right of use metric needs this field"))));
    }
}
