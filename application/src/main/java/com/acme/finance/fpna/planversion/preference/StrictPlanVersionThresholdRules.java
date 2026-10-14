package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionThresholdRules {
    private StrictPlanVersionThresholdRules() {}

    public static StrictPlanVersionThresholdValidator defaultStrictPlanVersionThresholdValidator() {
        return new StrictPlanVersionThresholdValidator(
                new ArrayList<>(List.of(
                        new StrictPlanVersionThresholdCostCenterLengthRule(3600),
                        new StrictPlanVersionThresholdCodePrefixRule("ACM"),
                        new StrictPlanVersionThresholdRequiredCodeRule("strict plan version threshold needs a value"),
                        new StrictPlanVersionThresholdRequiredCostCenterRule("strict plan version threshold needs an entry"),
                        new StrictPlanVersionThresholdLabelLengthRule(3600))));
    }
}
