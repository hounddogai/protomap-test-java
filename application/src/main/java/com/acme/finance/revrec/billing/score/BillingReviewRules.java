package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public final class BillingReviewRules {
    private BillingReviewRules() {}

    public static BillingReviewValidator defaultBillingReviewValidator() {
        return new BillingReviewValidator(
                new ArrayList<>(List.of(
                        new BillingReviewRequiredCodeRule("billing review needs a value"),
                        new BillingReviewRequiredTitleRule("billing review needs an entry"),
                        new BillingReviewCodeLengthRule(64),
                        new BillingReviewCodePrefixRule("OPS"),
                        new BillingReviewRequiredLabelRule("billing review needs a value"))));
    }
}
