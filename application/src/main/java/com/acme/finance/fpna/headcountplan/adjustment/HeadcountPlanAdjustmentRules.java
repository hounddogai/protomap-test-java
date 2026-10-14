package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAdjustmentRules {
    private HeadcountPlanAdjustmentRules() {}

    public static HeadcountPlanAdjustmentValidator defaultHeadcountPlanAdjustmentValidator() {
        return new HeadcountPlanAdjustmentValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanAdjustmentAllowedCodeRule(new ArrayList<>(List.of("primary", "global", "lenient"))),
                        new HeadcountPlanAdjustmentCodePrefixRule("OPS"),
                        new HeadcountPlanAdjustmentCodeLengthRule(16))));
    }
}
