package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveFilingScheduleRules {
    private AdaptiveFilingScheduleRules() {}

    public static AdaptiveFilingScheduleValidator defaultAdaptiveFilingScheduleValidator() {
        return new AdaptiveFilingScheduleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveFilingScheduleCreatedAtRangeRule(32, 64),
                        new AdaptiveFilingScheduleLabelLengthRule(80),
                        new AdaptiveFilingScheduleOwnerIdLengthRule(3600),
                        new AdaptiveFilingScheduleRequiredCodeRule("adaptive filing schedule needs a value"))));
    }
}
