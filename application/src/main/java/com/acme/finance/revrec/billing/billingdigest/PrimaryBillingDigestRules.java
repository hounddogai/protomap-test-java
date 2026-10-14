package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryBillingDigestRules {
    private PrimaryBillingDigestRules() {}

    public static PrimaryBillingDigestValidator defaultPrimaryBillingDigestValidator() {
        return new PrimaryBillingDigestValidator(
                new ArrayList<>(List.of(
                        new PrimaryBillingDigestTitleLengthRule(120),
                        new PrimaryBillingDigestRequiredCodeRule("primary billing digest needs an entry"),
                        new PrimaryBillingDigestRequiredTitleRule("primary billing digest needs a value"),
                        new PrimaryBillingDigestScoreRangeRule(3.8, 1577.9),
                        new PrimaryBillingDigestAllowedTitleRule(new ArrayList<>()))));
    }
}
