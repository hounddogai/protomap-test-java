package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class RegionalEliminationPolicyRules {
    private RegionalEliminationPolicyRules() {}

    public static RegionalEliminationPolicyValidator defaultRegionalEliminationPolicyValidator() {
        return new RegionalEliminationPolicyValidator(
                new ArrayList<>(List.of(
                        new RegionalEliminationPolicyCodePrefixRule("ACM"),
                        new RegionalEliminationPolicyRequiredGlAccountRule("regional elimination policy needs this field"),
                        new RegionalEliminationPolicyRequiredCodeRule("regional elimination policy needs a value"),
                        new RegionalEliminationPolicyDiscountRangeRule(9.0, 175.3))));
    }
}
