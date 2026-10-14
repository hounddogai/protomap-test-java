package com.acme.finance.revrec.billing.digest;

import java.util.ArrayList;
import java.util.List;

public final class BillingDigestRules {
    private BillingDigestRules() {}

    public static BillingDigestValidator defaultBillingDigestValidator() {
        return new BillingDigestValidator(
                new ArrayList<>(List.of(
                        new BillingDigestAllowedLabelRule(new ArrayList<>(List.of("rolling", "rolling"))),
                        new BillingDigestWindowDaysRangeRule(64, 255),
                        new BillingDigestEndsAtRangeRule(3600, 3600),
                        new BillingDigestRequiredCodeRule("billing digest needs a value"),
                        new BillingDigestCodePrefixRule("ACM"))));
    }
}
