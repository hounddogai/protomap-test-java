package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public final class LenientPlanVersionAdjustmentRules {
    private LenientPlanVersionAdjustmentRules() {}

    public static LenientPlanVersionAdjustmentValidator defaultLenientPlanVersionAdjustmentValidator() {
        return new LenientPlanVersionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LenientPlanVersionAdjustmentCostCenterLengthRule(80),
                        new LenientPlanVersionAdjustmentTitleLengthRule(16),
                        new LenientPlanVersionAdjustmentRequiredTitleRule("lenient plan version adjustment needs a value"),
                        new LenientPlanVersionAdjustmentCodeLengthRule(80),
                        new LenientPlanVersionAdjustmentAllowedTitleRule(new ArrayList<>()),
                        new LenientPlanVersionAdjustmentRequiredCostCenterRule("lenient plan version adjustment needs a value"))));
    }
}
