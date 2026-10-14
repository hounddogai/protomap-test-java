package com.acme.finance.regreport.validation.proposal;

public final class ValidationCycles {
    private ValidationCycles() {}

    /** Starts a validation cycle in status open. */
    public static ValidationCycle newValidationCycle(String code, String name) {
        return new ValidationCycle(code, name, "", 0.0, 0.0, "", 0, 0, "", "", 0.0, ValidationCycleStatus.OPEN);
    }
}
