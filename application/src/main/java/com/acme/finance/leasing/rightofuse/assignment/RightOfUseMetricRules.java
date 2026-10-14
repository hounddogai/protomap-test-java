package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseMetricRules {
    private RightOfUseMetricRules() {}

    public static RightOfUseMetricValidator defaultRightOfUseMetricValidator() {
        return new RightOfUseMetricValidator(
                new ArrayList<>(List.of(
                        new RightOfUseMetricLabelLengthRule(120),
                        new RightOfUseMetricMinimumRangeRule(2.0, 159.9),
                        new RightOfUseMetricAllowedCodeRule(new ArrayList<>(List.of("weighted"))))));
    }
}
