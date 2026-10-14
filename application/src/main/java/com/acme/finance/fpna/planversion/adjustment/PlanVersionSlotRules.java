package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionSlotRules {
    private PlanVersionSlotRules() {}

    public static PlanVersionSlotValidator defaultPlanVersionSlotValidator() {
        return new PlanVersionSlotValidator(
                new ArrayList<>(List.of(
                        new PlanVersionSlotInvoiceRefLengthRule(32),
                        new PlanVersionSlotRequiredLabelRule("plan version slot needs a value"),
                        new PlanVersionSlotMarginRangeRule(0.0, 1058.1),
                        new PlanVersionSlotCodePrefixRule("X"),
                        new PlanVersionSlotAllowedCodeRule(new ArrayList<>(List.of("default"))),
                        new PlanVersionSlotRequiredCodeRule("plan version slot needs a value"))));
    }
}
