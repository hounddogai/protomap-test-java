package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public final class BillingPreferenceRules {
    private BillingPreferenceRules() {}

    public static BillingPreferenceValidator defaultBillingPreferenceValidator() {
        return new BillingPreferenceValidator(
                new ArrayList<>(List.of(
                        new BillingPreferenceReviewerLengthRule(64),
                        new BillingPreferenceThresholdRangeRule(6.0, 3992.5),
                        new BillingPreferenceLabelLengthRule(1000),
                        new BillingPreferenceRateRangeRule(3.2, 3436.3),
                        new BillingPreferenceAllowedReviewerRule(new ArrayList<>()),
                        new BillingPreferenceValueDateRangeRule(32, 3600))));
    }
}
