package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public final class BillingProposalRules {
    private BillingProposalRules() {}

    public static BillingProposalValidator defaultBillingProposalValidator() {
        return new BillingProposalValidator(
                new ArrayList<>(List.of(
                        new BillingProposalTitleLengthRule(255),
                        new BillingProposalCodePrefixRule("X"),
                        new BillingProposalRequiredReviewerRule("billing proposal needs an entry"),
                        new BillingProposalSegmentLengthRule(255))));
    }
}
