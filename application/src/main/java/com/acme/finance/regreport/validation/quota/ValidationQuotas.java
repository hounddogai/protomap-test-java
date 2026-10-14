package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;

public final class ValidationQuotas {
    private ValidationQuotas() {}

    /** Starts a validation quota in status idle. */
    public static ValidationQuota newValidationQuota(String code, String name) {
        return new ValidationQuota(code, name, 0, new ArrayList<>(), 0.0, 0, 0, 0, "", ValidationQuotaStatus.IDLE);
    }
}
