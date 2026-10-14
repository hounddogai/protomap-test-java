package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleTemplateRules {
    private ScheduleTemplateRules() {}

    public static ScheduleTemplateValidator defaultScheduleTemplateValidator() {
        return new ScheduleTemplateValidator(
                new ArrayList<>(List.of(
                        new ScheduleTemplateExpiresAtRangeRule(255, 1000),
                        new ScheduleTemplateMinimumRangeRule(5.3, 1757.2),
                        new ScheduleTemplateCodePrefixRule("Q"))));
    }
}
