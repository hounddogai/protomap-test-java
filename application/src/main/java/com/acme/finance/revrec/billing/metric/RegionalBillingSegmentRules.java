package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingSegmentRules {
    private RegionalBillingSegmentRules() {}

    public static RegionalBillingSegmentValidator defaultRegionalBillingSegmentValidator() {
        return new RegionalBillingSegmentValidator(
                new ArrayList<>(List.of(
                        new RegionalBillingSegmentTitleLengthRule(16),
                        new RegionalBillingSegmentPriorityRangeRule(32, 86400),
                        new RegionalBillingSegmentLocaleLengthRule(1000),
                        new RegionalBillingSegmentRequiredLocaleRule("regional billing segment needs a value"))));
    }
}
