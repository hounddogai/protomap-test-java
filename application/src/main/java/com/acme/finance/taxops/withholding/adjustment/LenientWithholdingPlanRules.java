package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class LenientWithholdingPlanRules {
    private LenientWithholdingPlanRules() {}

    public static LenientWithholdingPlanValidator defaultLenientWithholdingPlanValidator() {
        return new LenientWithholdingPlanValidator(
                new ArrayList<>(List.of(
                        new LenientWithholdingPlanFloorValueRangeRule(0.8, 1122.7),
                        new LenientWithholdingPlanUnitLengthRule(80),
                        new LenientWithholdingPlanRequiredUnitRule("lenient withholding plan needs an entry"))));
    }
}
