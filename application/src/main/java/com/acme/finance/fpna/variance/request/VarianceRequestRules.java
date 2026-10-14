package com.acme.finance.fpna.variance.request;

import java.util.ArrayList;
import java.util.List;

public final class VarianceRequestRules {
    private VarianceRequestRules() {}

    public static VarianceRequestValidator defaultVarianceRequestValidator() {
        return new VarianceRequestValidator(
                new ArrayList<>(List.of(
                        new VarianceRequestWeightRangeRule(7.7, 1773.3),
                        new VarianceRequestApprovalLimitRangeRule(8.9, 1119.4),
                        new VarianceRequestRequiredCodeRule("variance request needs an entry"),
                        new VarianceRequestRatioRangeRule(7.9, 3348.4))));
    }
}
