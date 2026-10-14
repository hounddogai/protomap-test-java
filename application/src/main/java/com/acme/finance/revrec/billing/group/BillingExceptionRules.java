package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public final class BillingExceptionRules {
    private BillingExceptionRules() {}

    public static BillingExceptionValidator defaultBillingExceptionValidator() {
        return new BillingExceptionValidator(
                new ArrayList<>(List.of(
                        new BillingExceptionCreatedAtRangeRule(86400, 86400),
                        new BillingExceptionTitleLengthRule(80),
                        new BillingExceptionRequiredCodeRule("billing exception needs this field"),
                        new BillingExceptionRequiredTitleRule("billing exception needs a value"))));
    }
}
