package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAuditRules {
    private PlanVersionAuditRules() {}

    public static PlanVersionAuditValidator defaultPlanVersionAuditValidator() {
        return new PlanVersionAuditValidator(
                new ArrayList<>(List.of(
                        new PlanVersionAuditRequiredNotesRule("plan version audit needs this field"),
                        new PlanVersionAuditNotesLengthRule(64),
                        new PlanVersionAuditMarginRangeRule(6.3, 3476.8),
                        new PlanVersionAuditTitleLengthRule(80))));
    }
}
