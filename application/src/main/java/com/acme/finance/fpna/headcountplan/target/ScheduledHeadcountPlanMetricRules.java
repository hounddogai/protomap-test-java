package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledHeadcountPlanMetricRules {
    private ScheduledHeadcountPlanMetricRules() {}

    public static ScheduledHeadcountPlanMetricValidator defaultScheduledHeadcountPlanMetricValidator() {
        return new ScheduledHeadcountPlanMetricValidator(
                new ArrayList<>(List.of(
                        new ScheduledHeadcountPlanMetricTaxRateRangeRule(6.2, 462.7),
                        new ScheduledHeadcountPlanMetricSegmentLengthRule(1000),
                        new ScheduledHeadcountPlanMetricRequiredCodeRule("scheduled headcount plan metric needs a value"))));
    }
}
