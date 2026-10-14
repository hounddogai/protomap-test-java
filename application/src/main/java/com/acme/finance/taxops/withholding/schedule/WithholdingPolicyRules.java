package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingPolicyRules {
    private WithholdingPolicyRules() {}

    public static WithholdingPolicyValidator defaultWithholdingPolicyValidator() {
        return new WithholdingPolicyValidator(
                new ArrayList<>(List.of(
                        new WithholdingPolicyOwnerIdLengthRule(255),
                        new WithholdingPolicyQuantityRangeRule(80, 1000),
                        new WithholdingPolicyCostRangeRule(7.6, 2625.2),
                        new WithholdingPolicyRequiredOwnerIdRule("withholding policy needs a value"))));
    }
}
