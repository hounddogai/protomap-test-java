package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public final class BillingRollupRules {
    private BillingRollupRules() {}

    public static BillingRollupValidator defaultBillingRollupValidator() {
        return new BillingRollupValidator(
                new ArrayList<>(List.of(
                        new BillingRollupRequiredCodeRule("billing rollup needs this field"),
                        new BillingRollupCodeLengthRule(32),
                        new BillingRollupRequiredNameRule("billing rollup needs this field"))));
    }
}
