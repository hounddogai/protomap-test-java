package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAuditRules {
    private PolicyBreachAuditRules() {}

    public static PolicyBreachAuditValidator defaultPolicyBreachAuditValidator() {
        return new PolicyBreachAuditValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachAuditRequiredCodeRule("policy breach audit needs a value"),
                        new PolicyBreachAuditRequiredExternalRefRule("policy breach audit needs this field"),
                        new PolicyBreachAuditCodePrefixRule("OPS"))));
    }
}
