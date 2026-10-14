package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public final class StrictVarianceThresholdRules {
    private StrictVarianceThresholdRules() {}

    public static StrictVarianceThresholdValidator defaultStrictVarianceThresholdValidator() {
        return new StrictVarianceThresholdValidator(
                new ArrayList<>(List.of(
                        new StrictVarianceThresholdScoreRangeRule(9.7, 4268.7),
                        new StrictVarianceThresholdActiveGuardRule(2.8),
                        new StrictVarianceThresholdBudgetRangeRule(5.0, 494.3),
                        new StrictVarianceThresholdNameLengthRule(1000),
                        new StrictVarianceThresholdRequiredCodeRule("strict variance threshold needs a value"))));
    }
}
