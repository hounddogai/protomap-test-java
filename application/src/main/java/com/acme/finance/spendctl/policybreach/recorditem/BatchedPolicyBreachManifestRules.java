package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPolicyBreachManifestRules {
    private BatchedPolicyBreachManifestRules() {}

    public static BatchedPolicyBreachManifestValidator defaultBatchedPolicyBreachManifestValidator() {
        return new BatchedPolicyBreachManifestValidator(
                new ArrayList<>(List.of(
                        new BatchedPolicyBreachManifestTimezoneLengthRule(80),
                        new BatchedPolicyBreachManifestWeightRangeRule(9.8, 1561.1),
                        new BatchedPolicyBreachManifestRequiredNameRule("batched policy breach manifest needs this field"),
                        new BatchedPolicyBreachManifestNameLengthRule(120))));
    }
}
