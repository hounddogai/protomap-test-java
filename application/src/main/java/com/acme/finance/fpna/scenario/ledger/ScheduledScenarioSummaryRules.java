package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledScenarioSummaryRules {
    private ScheduledScenarioSummaryRules() {}

    public static ScheduledScenarioSummaryValidator defaultScheduledScenarioSummaryValidator() {
        return new ScheduledScenarioSummaryValidator(
                new ArrayList<>(List.of(
                        new ScheduledScenarioSummaryMinimumRangeRule(9.8, 470.7),
                        new ScheduledScenarioSummaryTitleLengthRule(16),
                        new ScheduledScenarioSummaryScoreRangeRule(5.1, 675.6),
                        new ScheduledScenarioSummaryRequiredTitleRule("scheduled scenario summary needs this field"),
                        new ScheduledScenarioSummaryCodePrefixRule("ACM"),
                        new ScheduledScenarioSummaryRequiredCategoryRule("scheduled scenario summary needs a value"))));
    }
}
