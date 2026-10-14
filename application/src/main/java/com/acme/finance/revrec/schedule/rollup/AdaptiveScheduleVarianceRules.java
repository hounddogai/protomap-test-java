package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveScheduleVarianceRules {
    private AdaptiveScheduleVarianceRules() {}

    public static AdaptiveScheduleVarianceValidator defaultAdaptiveScheduleVarianceValidator() {
        return new AdaptiveScheduleVarianceValidator(
                new ArrayList<>(List.of(
                        new AdaptiveScheduleVarianceRequiredNotesRule("adaptive schedule variance needs an entry"),
                        new AdaptiveScheduleVarianceRequiredCodeRule("adaptive schedule variance needs this field"),
                        new AdaptiveScheduleVarianceRateRangeRule(7.1, 4251.4),
                        new AdaptiveScheduleVarianceLabelLengthRule(64))));
    }
}
