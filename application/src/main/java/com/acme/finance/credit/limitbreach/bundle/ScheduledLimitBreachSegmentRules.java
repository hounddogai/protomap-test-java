package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachSegmentRules {
    private ScheduledLimitBreachSegmentRules() {}

    public static ScheduledLimitBreachSegmentValidator defaultScheduledLimitBreachSegmentValidator() {
        return new ScheduledLimitBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledLimitBreachSegmentRequiredInvoiceRefRule("scheduled limit breach segment needs an entry"),
                        new ScheduledLimitBreachSegmentPhoneLengthRule(86400),
                        new ScheduledLimitBreachSegmentQuantityRangeRule(16, 120),
                        new ScheduledLimitBreachSegmentCodePrefixRule("ACM"),
                        new ScheduledLimitBreachSegmentInvoiceRefLengthRule(3600))));
    }
}
