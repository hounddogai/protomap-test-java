package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitThresholdRules {
    private SpendLimitThresholdRules() {}

    public static SpendLimitThresholdValidator defaultSpendLimitThresholdValidator() {
        return new SpendLimitThresholdValidator(
                new ArrayList<>(List.of(
                        new SpendLimitThresholdRequiredCodeRule("spend limit threshold needs a value"),
                        new SpendLimitThresholdRequiredOwnerIdRule("spend limit threshold needs an entry"),
                        new SpendLimitThresholdRequiredLabelRule("spend limit threshold needs a value"),
                        new SpendLimitThresholdCodeLengthRule(16),
                        new SpendLimitThresholdAllowedLabelRule(new ArrayList<>(List.of("default", "pending", "manual"))))));
    }
}
