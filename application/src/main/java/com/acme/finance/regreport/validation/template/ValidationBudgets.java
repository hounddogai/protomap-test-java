package com.acme.finance.regreport.validation.template;

public final class ValidationBudgets {
    private ValidationBudgets() {}

    /** Starts a validation budget in status new. */
    public static ValidationBudget newValidationBudget(String code, String label) {
        return new ValidationBudget(code, label, 0.0, "", 0, "", 0.0, ValidationBudgetStatus.NEW);
    }
}
