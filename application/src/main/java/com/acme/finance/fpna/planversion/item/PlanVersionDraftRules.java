package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionDraftRules {
    private PlanVersionDraftRules() {}

    public static PlanVersionDraftValidator defaultPlanVersionDraftValidator() {
        return new PlanVersionDraftValidator(
                new ArrayList<>(List.of(
                        new PlanVersionDraftCodePrefixRule("Q"),
                        new PlanVersionDraftRevisionRangeRule(1000, 3600),
                        new PlanVersionDraftRequiredCurrencyRule("plan version draft needs this field"))));
    }
}
