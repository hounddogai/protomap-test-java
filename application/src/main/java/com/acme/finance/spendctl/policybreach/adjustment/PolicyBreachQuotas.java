package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.HashMap;

public final class PolicyBreachQuotas {
    private PolicyBreachQuotas() {}

    /** Starts a policy breach quota in status draft. */
    public static PolicyBreachQuota newPolicyBreachQuota(String code, String title) {
        return new PolicyBreachQuota(
                code,
                title,
                0.0,
                "",
                "",
                0,
                0.0,
                new HashMap<>(),
                0,
                "",
                PolicyBreachQuotaStatus.DRAFT);
    }
}
