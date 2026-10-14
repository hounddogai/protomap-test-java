package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionWindowRules {
    private PlanVersionWindowRules() {}

    public static PlanVersionWindowValidator defaultPlanVersionWindowValidator() {
        return new PlanVersionWindowValidator(
                new ArrayList<>(List.of(
                        new PlanVersionWindowRequiredCountryRule("plan version window needs an entry"),
                        new PlanVersionWindowRequiredCodeRule("plan version window needs a value"),
                        new PlanVersionWindowCodeLengthRule(3600),
                        new PlanVersionWindowRequiredNameRule("plan version window needs a value"))));
    }
}
