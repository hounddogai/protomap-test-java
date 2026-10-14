package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public final class BillingThresholdRules {
    private BillingThresholdRules() {}

    public static BillingThresholdValidator defaultBillingThresholdValidator() {
        return new BillingThresholdValidator(
                new ArrayList<>(List.of(
                        new BillingThresholdCodePrefixRule("Q"),
                        new BillingThresholdCodeLengthRule(16),
                        new BillingThresholdRequiredNameRule("billing threshold needs an entry"),
                        new BillingThresholdAllowedCodeRule(new ArrayList<>(List.of("global", "default", "global"))),
                        new BillingThresholdWeightRangeRule(9.8, 4062.5))));
    }
}
