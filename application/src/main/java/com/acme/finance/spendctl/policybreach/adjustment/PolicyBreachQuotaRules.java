package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachQuotaRules {
    private PolicyBreachQuotaRules() {}

    public static PolicyBreachQuotaValidator defaultPolicyBreachQuotaValidator() {
        return new PolicyBreachQuotaValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachQuotaCostCenterLengthRule(64),
                        new PolicyBreachQuotaCodeLengthRule(255),
                        new PolicyBreachQuotaRevisionRangeRule(1000, 86400))));
    }
}
