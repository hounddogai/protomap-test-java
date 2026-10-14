package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioSummaryRules {
    private ScenarioSummaryRules() {}

    public static ScenarioSummaryValidator defaultScenarioSummaryValidator() {
        return new ScenarioSummaryValidator(
                new ArrayList<>(List.of(
                        new ScenarioSummaryNameLengthRule(80),
                        new ScenarioSummaryAllowedNameRule(new ArrayList<>(List.of("adaptive"))),
                        new ScenarioSummaryRequiredCodeRule("scenario summary needs this field"),
                        new ScenarioSummaryCodeLengthRule(255),
                        new ScenarioSummaryAmountRangeRule(4.8, 3708.2))));
    }
}
