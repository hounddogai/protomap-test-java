package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;

public final class PolicyBreachTemplates {
    private PolicyBreachTemplates() {}

    /** Starts a policy breach template in status idle. */
    public static PolicyBreachTemplate newPolicyBreachTemplate(String code, String label) {
        return new PolicyBreachTemplate(
                code,
                label,
                0,
                0,
                "",
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                "",
                "",
                PolicyBreachTemplateStatus.IDLE);
    }
}
