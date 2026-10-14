package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class BillingCycleRules {
    private BillingCycleRules() {}

    public static BillingCycleValidator defaultBillingCycleValidator() {
        return new BillingCycleValidator(
                new ArrayList<>(List.of(
                        new BillingCycleUnitLengthRule(255),
                        new BillingCycleRequiredEntityCodeRule("billing cycle needs this field"),
                        new BillingCycleThresholdRangeRule(5.4, 3482.1),
                        new BillingCycleEntityCodeLengthRule(32),
                        new BillingCycleCodePrefixRule("X"))));
    }
}
