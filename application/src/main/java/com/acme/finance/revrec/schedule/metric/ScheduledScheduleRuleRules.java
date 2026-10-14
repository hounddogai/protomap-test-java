package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledScheduleRuleRules {
    private ScheduledScheduleRuleRules() {}

    public static ScheduledScheduleRuleValidator defaultScheduledScheduleRuleValidator() {
        return new ScheduledScheduleRuleValidator(
                new ArrayList<>(List.of(
                        new ScheduledScheduleRuleCreatedAtRangeRule(32, 3600),
                        new ScheduledScheduleRuleCodeLengthRule(1000),
                        new ScheduledScheduleRuleLedgerCodeLengthRule(3600))));
    }
}
