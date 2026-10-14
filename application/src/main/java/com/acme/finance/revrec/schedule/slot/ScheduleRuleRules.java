package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleRuleRules {
    private ScheduleRuleRules() {}

    public static ScheduleRuleValidator defaultScheduleRuleValidator() {
        return new ScheduleRuleValidator(
                new ArrayList<>(List.of(
                        new ScheduleRuleStartsAtRangeRule(64, 1000),
                        new ScheduleRulePrincipalRangeRule(7.5, 3819.3),
                        new ScheduleRuleAllowedCounterpartyRule(new ArrayList<>(List.of("default", "weighted"))),
                        new ScheduleRuleApprovedGuardRule(1000),
                        new ScheduleRuleSummaryLengthRule(80))));
    }
}
