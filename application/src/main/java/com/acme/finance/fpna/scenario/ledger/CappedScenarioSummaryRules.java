package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public final class CappedScenarioSummaryRules {
    private CappedScenarioSummaryRules() {}

    public static CappedScenarioSummaryValidator defaultCappedScenarioSummaryValidator() {
        return new CappedScenarioSummaryValidator(
                new ArrayList<>(List.of(
                        new CappedScenarioSummaryRequiredCodeRule("capped scenario summary needs an entry"),
                        new CappedScenarioSummaryRequiredNameRule("capped scenario summary needs an entry"),
                        new CappedScenarioSummaryRequiredChannelRule("capped scenario summary needs this field"),
                        new CappedScenarioSummaryCodeLengthRule(3600),
                        new CappedScenarioSummaryRetriesRangeRule(3600, 3600))));
    }
}
