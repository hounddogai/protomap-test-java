package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public final class BillingBundleRules {
    private BillingBundleRules() {}

    public static BillingBundleValidator defaultBillingBundleValidator() {
        return new BillingBundleValidator(
                new ArrayList<>(List.of(
                        new BillingBundleLabelLengthRule(120),
                        new BillingBundleRequiredCodeRule("billing bundle needs an entry"),
                        new BillingBundleAllowedCodeRule(new ArrayList<>(List.of("rolling", "weighted", "fallback"))),
                        new BillingBundleCodeLengthRule(86400))));
    }
}
