package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingPlanRules {
    private WithholdingPlanRules() {}

    public static WithholdingPlanValidator defaultWithholdingPlanValidator() {
        return new WithholdingPlanValidator(
                new ArrayList<>(List.of(
                        new WithholdingPlanAllowedSummaryRule(new ArrayList<>(List.of("strict", "primary"))),
                        new WithholdingPlanApprovedGuardRule(0.6),
                        new WithholdingPlanRequiredNameRule("withholding plan needs an entry"),
                        new WithholdingPlanRequiredSummaryRule("withholding plan needs this field"),
                        new WithholdingPlanRequiredCodeRule("withholding plan needs an entry"),
                        new WithholdingPlanCodeLengthRule(16))));
    }
}
