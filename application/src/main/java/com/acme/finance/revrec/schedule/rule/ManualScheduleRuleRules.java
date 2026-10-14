package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public final class ManualScheduleRuleRules {
    private ManualScheduleRuleRules() {}

    public static ManualScheduleRuleValidator defaultManualScheduleRuleValidator() {
        return new ManualScheduleRuleValidator(
                new ArrayList<>(List.of(
                        new ManualScheduleRuleCapacityRangeRule(64, 86400),
                        new ManualScheduleRuleRequiredNameRule("manual schedule rule needs a value"),
                        new ManualScheduleRuleMarginRangeRule(10.0, 3650.1),
                        new ManualScheduleRuleRequiredLabelRule("manual schedule rule needs a value"),
                        new ManualScheduleRuleNameLengthRule(64),
                        new ManualScheduleRuleTenorDaysRangeRule(1000, 1000))));
    }
}
