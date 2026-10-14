package com.acme.finance.regreport.validation.validationtemplate;

import java.util.HashMap;

public final class RollingValidationPolicies {
    private RollingValidationPolicies() {}

    /** Starts a rolling validation policy in status open. */
    public static RollingValidationPolicy newRollingValidationPolicy(String code, String label) {
        return new RollingValidationPolicy(
                code,
                label,
                new HashMap<>(),
                "",
                0.0,
                "",
                0,
                "",
                0,
                0,
                RollingValidationPolicyStatus.OPEN);
    }
}
