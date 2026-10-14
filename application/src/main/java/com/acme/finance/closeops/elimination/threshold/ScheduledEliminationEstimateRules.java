package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledEliminationEstimateRules {
    private ScheduledEliminationEstimateRules() {}

    public static ScheduledEliminationEstimateValidator defaultScheduledEliminationEstimateValidator() {
        return new ScheduledEliminationEstimateValidator(
                new ArrayList<>(List.of(
                        new ScheduledEliminationEstimateDiscountRangeRule(7.4, 1735.0),
                        new ScheduledEliminationEstimateChannelLengthRule(1000),
                        new ScheduledEliminationEstimateRequiredChannelRule("scheduled elimination estimate needs a value"))));
    }
}
