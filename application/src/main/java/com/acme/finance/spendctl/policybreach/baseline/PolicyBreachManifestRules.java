package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachManifestRules {
    private PolicyBreachManifestRules() {}

    public static PolicyBreachManifestValidator defaultPolicyBreachManifestValidator() {
        return new PolicyBreachManifestValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachManifestOwnerIdLengthRule(1000),
                        new PolicyBreachManifestBatchSizeRangeRule(255, 86400),
                        new PolicyBreachManifestLabelLengthRule(64),
                        new PolicyBreachManifestCodePrefixRule("ACM"))));
    }
}
