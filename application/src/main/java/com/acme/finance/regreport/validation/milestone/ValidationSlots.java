package com.acme.finance.regreport.validation.milestone;

public final class ValidationSlots {
    private ValidationSlots() {}

    /** Starts a validation slot in status requested. */
    public static ValidationSlot newValidationSlot(String code, String name) {
        return new ValidationSlot(code, name, 0.0, 0, 0, 0.0, 0, 0.0, 0, ValidationSlotStatus.REQUESTED);
    }
}
