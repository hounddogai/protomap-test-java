package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultScheduleVarianceRules {
    private DefaultScheduleVarianceRules() {}

    public static DefaultScheduleVarianceValidator defaultDefaultScheduleVarianceValidator() {
        return new DefaultScheduleVarianceValidator(
                new ArrayList<>(List.of(
                        new DefaultScheduleVarianceRequiredCodeRule("default schedule variance needs this field"),
                        new DefaultScheduleVarianceCodePrefixRule("Q"),
                        new DefaultScheduleVarianceRequiredTitleRule("default schedule variance needs an entry"))));
    }
}
