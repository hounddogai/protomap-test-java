package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAdjustmentRules {
    private PlanVersionAdjustmentRules() {}

    public static PlanVersionAdjustmentValidator defaultPlanVersionAdjustmentValidator() {
        return new PlanVersionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new PlanVersionAdjustmentAmountRangeRule(7.5, 3618.8),
                        new PlanVersionAdjustmentCodePrefixRule("REF"),
                        new PlanVersionAdjustmentDescriptionLengthRule(86400))));
    }
}
