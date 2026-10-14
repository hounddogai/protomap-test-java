package com.acme.finance.regreport.validation.template;

public final class ValidationPlans {
    private ValidationPlans() {}

    /** Starts a validation plan in status planned. */
    public static ValidationPlan newValidationPlan(String code, String name) {
        return new ValidationPlan(code, name, "", "", "", "", 0.0, ValidationPlanStatus.PLANNED);
    }
}
