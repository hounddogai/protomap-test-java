package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public final class BillingWindowRules {
    private BillingWindowRules() {}

    public static BillingWindowValidator defaultBillingWindowValidator() {
        return new BillingWindowValidator(
                new ArrayList<>(List.of(
                        new BillingWindowNotesLengthRule(16),
                        new BillingWindowRequiredEntityCodeRule("billing window needs an entry"),
                        new BillingWindowInterestRateRangeRule(8.7, 519.0),
                        new BillingWindowAllowedEntityCodeRule(new ArrayList<>(List.of("capped", "batched"))))));
    }
}
