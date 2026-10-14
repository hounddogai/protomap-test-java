package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public final class EliminationPolicyRules {
    private EliminationPolicyRules() {}

    public static EliminationPolicyValidator defaultEliminationPolicyValidator() {
        return new EliminationPolicyValidator(
                new ArrayList<>(List.of(
                        new EliminationPolicyCapacityRangeRule(32, 255),
                        new EliminationPolicyRequiredCodeRule("elimination policy needs this field"),
                        new EliminationPolicyCreatedAtRangeRule(80, 255),
                        new EliminationPolicyRequiredNameRule("elimination policy needs an entry"))));
    }
}
