package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public final class BatchedScenarioOverrideRules {
    private BatchedScenarioOverrideRules() {}

    public static BatchedScenarioOverrideValidator defaultBatchedScenarioOverrideValidator() {
        return new BatchedScenarioOverrideValidator(
                new ArrayList<>(List.of(
                        new BatchedScenarioOverrideCategoryLengthRule(86400),
                        new BatchedScenarioOverrideBookingDateRangeRule(255, 1000),
                        new BatchedScenarioOverrideCodeLengthRule(120),
                        new BatchedScenarioOverrideRequiredCategoryRule("batched scenario override needs a value"))));
    }
}
