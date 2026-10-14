package com.acme.finance.regreport.validation.milestone;

public final class ValidationMilestones {
    private ValidationMilestones() {}

    /** Starts a validation milestone in status open. */
    public static ValidationMilestone newValidationMilestone(String code, String name) {
        return new ValidationMilestone(code, name, 0.0, 0.0, "", "", 0, "", 0.0, ValidationMilestoneStatus.OPEN);
    }
}
