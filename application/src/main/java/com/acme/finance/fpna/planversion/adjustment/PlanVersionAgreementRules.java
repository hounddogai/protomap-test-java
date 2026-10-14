package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAgreementRules {
    private PlanVersionAgreementRules() {}

    public static PlanVersionAgreementValidator defaultPlanVersionAgreementValidator() {
        return new PlanVersionAgreementValidator(
                new ArrayList<>(List.of(
                        new PlanVersionAgreementWeightRangeRule(5.6, 1591.6),
                        new PlanVersionAgreementRequiredTitleRule("plan version agreement needs an entry"),
                        new PlanVersionAgreementLedgerCodeLengthRule(64),
                        new PlanVersionAgreementAllowedSummaryRule(new ArrayList<>(List.of("scheduled", "regional"))))));
    }
}
