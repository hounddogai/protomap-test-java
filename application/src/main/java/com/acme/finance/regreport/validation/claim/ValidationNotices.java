package com.acme.finance.regreport.validation.claim;

public final class ValidationNotices {
    private ValidationNotices() {}

    /** Starts a validation notice in status proposed. */
    public static ValidationNotice newValidationNotice(String code, String name) {
        return new ValidationNotice(code, name, 0.0, "", 0.0, 0.0, 0.0, 0.0, ValidationNoticeStatus.PROPOSED);
    }
}
