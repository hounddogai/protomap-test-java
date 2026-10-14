package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CovenantBudgetRules {
    private CovenantBudgetRules() {}

    public static CovenantBudgetValidator defaultCovenantBudgetValidator() {
        return new CovenantBudgetValidator(
                new ArrayList<>(List.of(
                        new CovenantBudgetRequiredCodeRule("covenant budget needs this field"),
                        new CovenantBudgetAllowedCodeRule(new ArrayList<>()),
                        new CovenantBudgetRequiredTitleRule("covenant budget needs this field"))));
    }
}
