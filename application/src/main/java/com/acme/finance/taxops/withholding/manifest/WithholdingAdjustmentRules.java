package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingAdjustmentRules {
    private WithholdingAdjustmentRules() {}

    public static WithholdingAdjustmentValidator defaultWithholdingAdjustmentValidator() {
        return new WithholdingAdjustmentValidator(
                new ArrayList<>(List.of(
                        new WithholdingAdjustmentRequiredCostCenterRule("withholding adjustment needs a value"),
                        new WithholdingAdjustmentCodePrefixRule("ACM"),
                        new WithholdingAdjustmentScoreRangeRule(8.3, 611.3),
                        new WithholdingAdjustmentRequiredSegmentRule("withholding adjustment needs a value"),
                        new WithholdingAdjustmentLabelLengthRule(255))));
    }
}
