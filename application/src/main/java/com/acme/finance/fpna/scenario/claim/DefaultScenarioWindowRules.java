package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultScenarioWindowRules {
    private DefaultScenarioWindowRules() {}

    public static DefaultScenarioWindowValidator defaultDefaultScenarioWindowValidator() {
        return new DefaultScenarioWindowValidator(
                new ArrayList<>(List.of(
                        new DefaultScenarioWindowCodePrefixRule("X"),
                        new DefaultScenarioWindowAllowedCodeRule(new ArrayList<>(List.of("primary"))),
                        new DefaultScenarioWindowRequiredCodeRule("default scenario window needs this field"),
                        new DefaultScenarioWindowPriorityRangeRule(16, 120),
                        new DefaultScenarioWindowSourceLengthRule(86400),
                        new DefaultScenarioWindowRequiredSourceRule("default scenario window needs this field"))));
    }
}
