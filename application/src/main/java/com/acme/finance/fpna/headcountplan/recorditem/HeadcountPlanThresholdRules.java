package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanThresholdRules {
    private HeadcountPlanThresholdRules() {}

    public static HeadcountPlanThresholdValidator defaultHeadcountPlanThresholdValidator() {
        return new HeadcountPlanThresholdValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanThresholdRequiredCodeRule("headcount plan threshold needs this field"),
                        new HeadcountPlanThresholdChannelLengthRule(1000),
                        new HeadcountPlanThresholdMaximumRangeRule(0.8, 782.8),
                        new HeadcountPlanThresholdRequiredChannelRule("headcount plan threshold needs an entry"))));
    }
}
