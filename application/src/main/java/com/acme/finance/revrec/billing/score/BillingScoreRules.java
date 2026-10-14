package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public final class BillingScoreRules {
    private BillingScoreRules() {}

    public static BillingScoreValidator defaultBillingScoreValidator() {
        return new BillingScoreValidator(
                new ArrayList<>(List.of(
                        new BillingScoreRequiredLabelRule("billing score needs an entry"),
                        new BillingScoreCodeLengthRule(86400),
                        new BillingScoreEndsAtRangeRule(120, 255),
                        new BillingScoreContactEmailLengthRule(1000),
                        new BillingScoreLabelLengthRule(32),
                        new BillingScoreMaximumRangeRule(8.6, 4221.5))));
    }
}
