package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementPolicyRules {
    private RemeasurementPolicyRules() {}

    public static RemeasurementPolicyValidator defaultRemeasurementPolicyValidator() {
        return new RemeasurementPolicyValidator(
                new ArrayList<>(List.of(
                        new RemeasurementPolicyCeilingRangeRule(2.6, 3685.6),
                        new RemeasurementPolicyCodePrefixRule("Q"),
                        new RemeasurementPolicyArchivedGuardRule(32),
                        new RemeasurementPolicyPriorityRangeRule(64, 80))));
    }
}
