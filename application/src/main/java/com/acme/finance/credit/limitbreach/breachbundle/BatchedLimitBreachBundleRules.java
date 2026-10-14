package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLimitBreachBundleRules {
    private BatchedLimitBreachBundleRules() {}

    public static BatchedLimitBreachBundleValidator defaultBatchedLimitBreachBundleValidator() {
        return new BatchedLimitBreachBundleValidator(
                new ArrayList<>(List.of(
                        new BatchedLimitBreachBundleUnitLengthRule(16),
                        new BatchedLimitBreachBundleCodeLengthRule(255),
                        new BatchedLimitBreachBundleCategoryLengthRule(255))));
    }
}
