package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public final class StrictPolicyBreachClaimRules {
    private StrictPolicyBreachClaimRules() {}

    public static StrictPolicyBreachClaimValidator defaultStrictPolicyBreachClaimValidator() {
        return new StrictPolicyBreachClaimValidator(
                new ArrayList<>(List.of(
                        new StrictPolicyBreachClaimRequiredCodeRule("strict policy breach claim needs a value"),
                        new StrictPolicyBreachClaimCodeLengthRule(120),
                        new StrictPolicyBreachClaimCategoryLengthRule(1000),
                        new StrictPolicyBreachClaimCodePrefixRule("X"),
                        new StrictPolicyBreachClaimRequiredLabelRule("strict policy breach claim needs this field"))));
    }
}
