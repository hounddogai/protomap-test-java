package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionBudgetRules {
    private PlanVersionBudgetRules() {}

    public static PlanVersionBudgetValidator defaultPlanVersionBudgetValidator() {
        return new PlanVersionBudgetValidator(
                new ArrayList<>(List.of(
                        new PlanVersionBudgetRequiredInvoiceRefRule("plan version budget needs an entry"),
                        new PlanVersionBudgetRequiredCodeRule("plan version budget needs a value"),
                        new PlanVersionBudgetAllowedNameRule(new ArrayList<>(List.of("regional", "weighted"))),
                        new PlanVersionBudgetCeilingRangeRule(3.7, 1436.5),
                        new PlanVersionBudgetGraceDaysRangeRule(1000, 3600))));
    }
}
