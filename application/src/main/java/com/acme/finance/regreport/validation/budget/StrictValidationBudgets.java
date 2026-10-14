package com.acme.finance.regreport.validation.budget;

public final class StrictValidationBudgets {
    private StrictValidationBudgets() {}

    /** Starts a strict validation budget in status requested. */
    public static StrictValidationBudget newStrictValidationBudget(String code, String name) {
        return new StrictValidationBudget(code, name, "", false, 0, 0, StrictValidationBudgetStatus.REQUESTED);
    }
}
