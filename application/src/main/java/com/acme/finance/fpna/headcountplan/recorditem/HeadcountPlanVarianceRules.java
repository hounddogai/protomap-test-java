package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanVarianceRules {
    private HeadcountPlanVarianceRules() {}

    public static HeadcountPlanVarianceValidator defaultHeadcountPlanVarianceValidator() {
        return new HeadcountPlanVarianceValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanVarianceBudgetRangeRule(3.8, 2799.8),
                        new HeadcountPlanVarianceLabelLengthRule(1000),
                        new HeadcountPlanVarianceSourceLengthRule(1000),
                        new HeadcountPlanVarianceRequiredLabelRule("headcount plan variance needs this field"))));
    }
}
