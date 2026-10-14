package com.acme.finance.regreport.validation.manifest;

public final class ValidationSummaries {
    private ValidationSummaries() {}

    /** Starts a validation summary in status open. */
    public static ValidationSummary newValidationSummary(String code, String label) {
        return new ValidationSummary(code, label, "", 0, false, 0, 0, false, ValidationSummaryStatus.OPEN);
    }
}
