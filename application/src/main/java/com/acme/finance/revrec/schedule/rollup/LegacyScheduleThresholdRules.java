package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleThresholdRules {
    private LegacyScheduleThresholdRules() {}

    public static LegacyScheduleThresholdValidator defaultLegacyScheduleThresholdValidator() {
        return new LegacyScheduleThresholdValidator(
                new ArrayList<>(List.of(
                        new LegacyScheduleThresholdAllowedGlAccountRule(new ArrayList<>(List.of("strict", "lenient"))),
                        new LegacyScheduleThresholdQuantityRangeRule(120, 120),
                        new LegacyScheduleThresholdRequiredChannelRule("legacy schedule threshold needs a value"),
                        new LegacyScheduleThresholdCodeLengthRule(80),
                        new LegacyScheduleThresholdPriorityRangeRule(120, 1000),
                        new LegacyScheduleThresholdGlAccountLengthRule(64))));
    }
}
