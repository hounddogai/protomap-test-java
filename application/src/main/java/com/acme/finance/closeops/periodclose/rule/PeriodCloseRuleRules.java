package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseRuleRules {
    private PeriodCloseRuleRules() {}

    public static PeriodCloseRuleValidator defaultPeriodCloseRuleValidator() {
        return new PeriodCloseRuleValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseRuleRequiredNameRule("period close rule needs this field"),
                        new PeriodCloseRuleRevisionRangeRule(120, 1000),
                        new PeriodCloseRuleRequiredCodeRule("period close rule needs an entry"),
                        new PeriodCloseRuleWindowDaysRangeRule(255, 255),
                        new PeriodCloseRuleBatchSizeRangeRule(32, 255))));
    }
}
