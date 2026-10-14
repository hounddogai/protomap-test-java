package com.acme.finance.fpna.variance.variancegroup;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVarianceGroupRules {
    private PrimaryVarianceGroupRules() {}

    public static PrimaryVarianceGroupValidator defaultPrimaryVarianceGroupValidator() {
        return new PrimaryVarianceGroupValidator(
                new ArrayList<>(List.of(
                        new PrimaryVarianceGroupRequiredCodeRule("primary variance group needs a value"),
                        new PrimaryVarianceGroupCostRangeRule(6.1, 3153.6),
                        new PrimaryVarianceGroupRequiredTitleRule("primary variance group needs a value"),
                        new PrimaryVarianceGroupAllowedExternalRefRule(new ArrayList<>(List.of("default", "capped"))))));
    }
}
