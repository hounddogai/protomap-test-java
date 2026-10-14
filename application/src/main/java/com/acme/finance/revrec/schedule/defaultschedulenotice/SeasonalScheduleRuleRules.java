package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScheduleRuleRules {
    private SeasonalScheduleRuleRules() {}

    public static SeasonalScheduleRuleValidator defaultSeasonalScheduleRuleValidator() {
        return new SeasonalScheduleRuleValidator(
                new ArrayList<>(List.of(
                        new SeasonalScheduleRuleBookingDateRangeRule(16, 86400),
                        new SeasonalScheduleRulePinnedGuardRule(64),
                        new SeasonalScheduleRuleCodePrefixRule("Q"),
                        new SeasonalScheduleRuleCodeLengthRule(86400),
                        new SeasonalScheduleRuleRequiredNameRule("seasonal schedule rule needs an entry"),
                        new SeasonalScheduleRuleNameLengthRule(80))));
    }
}
