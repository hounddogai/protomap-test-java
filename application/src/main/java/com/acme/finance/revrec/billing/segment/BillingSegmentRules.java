package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public final class BillingSegmentRules {
    private BillingSegmentRules() {}

    public static BillingSegmentValidator defaultBillingSegmentValidator() {
        return new BillingSegmentValidator(
                new ArrayList<>(List.of(
                        new BillingSegmentExternalRefLengthRule(80),
                        new BillingSegmentExposureRangeRule(0.2, 978.1),
                        new BillingSegmentAllowedExternalRefRule(new ArrayList<>(List.of("default", "scheduled", "capped"))),
                        new BillingSegmentGraceDaysRangeRule(32, 1000),
                        new BillingSegmentCodePrefixRule("Q"))));
    }
}
