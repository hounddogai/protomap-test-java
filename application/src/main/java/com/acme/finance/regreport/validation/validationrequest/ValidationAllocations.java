package com.acme.finance.regreport.validation.validationrequest;

public final class ValidationAllocations {
    private ValidationAllocations() {}

    /** Starts a validation allocation in status planned. */
    public static ValidationAllocation newValidationAllocation(String code, String label) {
        return new ValidationAllocation(code, label, 0.0, 0.0, "", ValidationAllocationStatus.PLANNED);
    }
}
