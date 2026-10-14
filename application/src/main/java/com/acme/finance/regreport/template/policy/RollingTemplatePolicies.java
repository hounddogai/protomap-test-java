package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;

public final class RollingTemplatePolicies {
    private RollingTemplatePolicies() {}

    /** Starts a rolling template policy in status requested. */
    public static RollingTemplatePolicy newRollingTemplatePolicy(String code, String label) {
        return new RollingTemplatePolicy(
                code,
                label,
                "",
                0,
                0.0,
                new ArrayList<>(),
                0,
                0,
                "",
                RollingTemplatePolicyStatus.REQUESTED);
    }
}
