package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnPolicyRules {
    private StrictTaxReturnPolicyRules() {}

    public static StrictTaxReturnPolicyValidator defaultStrictTaxReturnPolicyValidator() {
        return new StrictTaxReturnPolicyValidator(
                new ArrayList<>(List.of(
                        new StrictTaxReturnPolicyRequiredLocaleRule("strict tax return policy needs an entry"),
                        new StrictTaxReturnPolicyApprovalLimitRangeRule(8.7, 3165.3),
                        new StrictTaxReturnPolicyCodeLengthRule(1000),
                        new StrictTaxReturnPolicyPriorityRangeRule(16, 1000),
                        new StrictTaxReturnPolicyRequiredTitleRule("strict tax return policy needs an entry"))));
    }
}
