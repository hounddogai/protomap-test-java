package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class StrictPerformanceObligationCheckpointRules {
    private StrictPerformanceObligationCheckpointRules() {}

    public static StrictPerformanceObligationCheckpointValidator defaultStrictPerformanceObligationCheckpointValidator() {
        return new StrictPerformanceObligationCheckpointValidator(
                new ArrayList<>(List.of(
                        new StrictPerformanceObligationCheckpointCodeLengthRule(86400),
                        new StrictPerformanceObligationCheckpointCeilingRangeRule(2.6, 1243.1),
                        new StrictPerformanceObligationCheckpointRequiredCodeRule(
                                "strict performance obligation checkpoint needs an entry"),
                        new StrictPerformanceObligationCheckpointRequiredTitleRule(
                                "strict performance obligation checkpoint needs a value"))));
    }
}
