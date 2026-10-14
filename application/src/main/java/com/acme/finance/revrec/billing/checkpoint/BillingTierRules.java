package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class BillingTierRules {
    private BillingTierRules() {}

    public static BillingTierValidator defaultBillingTierValidator() {
        return new BillingTierValidator(
                new ArrayList<>(List.of(
                        new BillingTierRequiredTitleRule("billing tier needs a value"),
                        new BillingTierAllowedCodeRule(new ArrayList<>(List.of("regional", "adaptive"))),
                        new BillingTierReviewerLengthRule(86400),
                        new BillingTierCodePrefixRule("OPS"),
                        new BillingTierCodeLengthRule(1000),
                        new BillingTierRequiredReviewerRule("billing tier needs this field"))));
    }
}
