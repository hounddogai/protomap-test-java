package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanAdjustmentRules {
    private FallbackHeadcountPlanAdjustmentRules() {}

    public static FallbackHeadcountPlanAdjustmentValidator defaultFallbackHeadcountPlanAdjustmentValidator() {
        return new FallbackHeadcountPlanAdjustmentValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanAdjustmentAllowedCategoryRule(
                                new ArrayList<>(List.of("tiered", "regional", "weighted"))),
                        new FallbackHeadcountPlanAdjustmentCategoryLengthRule(255),
                        new FallbackHeadcountPlanAdjustmentRequiredCodeRule("fallback headcount plan adjustment needs a value"),
                        new FallbackHeadcountPlanAdjustmentDiscountRangeRule(4.9, 1639.7),
                        new FallbackHeadcountPlanAdjustmentSourceLengthRule(64),
                        new FallbackHeadcountPlanAdjustmentCodeLengthRule(255))));
    }
}
