package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachDraftRules {
    private PolicyBreachDraftRules() {}

    public static PolicyBreachDraftValidator defaultPolicyBreachDraftValidator() {
        return new PolicyBreachDraftValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachDraftCodeLengthRule(255),
                        new PolicyBreachDraftNameLengthRule(32),
                        new PolicyBreachDraftTitleLengthRule(16))));
    }
}
