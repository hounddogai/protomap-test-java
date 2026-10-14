package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BillingProfileRules {
    private BillingProfileRules() {}

    public static BillingProfileValidator defaultBillingProfileValidator() {
        return new BillingProfileValidator(
                new ArrayList<>(List.of(
                        new BillingProfileEndsAtRangeRule(16, 120),
                        new BillingProfileLabelLengthRule(255),
                        new BillingProfileAllowedCodeRule(new ArrayList<>(List.of("lenient", "lenient"))),
                        new BillingProfileArchivedGuardRule(8.8),
                        new BillingProfilePhoneLengthRule(120))));
    }
}
