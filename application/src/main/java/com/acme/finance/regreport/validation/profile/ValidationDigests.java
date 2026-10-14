package com.acme.finance.regreport.validation.profile;

public final class ValidationDigests {
    private ValidationDigests() {}

    /** Starts a validation digest in status proposed. */
    public static ValidationDigest newValidationDigest(String code, String name) {
        return new ValidationDigest(code, name, 0, 0, 0.0, "", "", "", "", 0, ValidationDigestStatus.PROPOSED);
    }
}
