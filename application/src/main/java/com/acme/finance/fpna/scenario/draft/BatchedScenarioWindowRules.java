package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public final class BatchedScenarioWindowRules {
    private BatchedScenarioWindowRules() {}

    public static BatchedScenarioWindowValidator defaultBatchedScenarioWindowValidator() {
        return new BatchedScenarioWindowValidator(
                new ArrayList<>(List.of(
                        new BatchedScenarioWindowCodePrefixRule("X"),
                        new BatchedScenarioWindowWeightRangeRule(4.5, 2364.9),
                        new BatchedScenarioWindowRequiredTitleRule("batched scenario window needs a value"),
                        new BatchedScenarioWindowAllowedSegmentRule(new ArrayList<>(List.of("default", "fallback", "fallback"))))));
    }
}
