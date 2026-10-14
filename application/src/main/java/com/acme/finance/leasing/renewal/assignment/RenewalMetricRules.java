package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RenewalMetricRules {
    private RenewalMetricRules() {}

    public static RenewalMetricValidator defaultRenewalMetricValidator() {
        return new RenewalMetricValidator(
                new ArrayList<>(List.of(
                        new RenewalMetricTitleLengthRule(255),
                        new RenewalMetricRequiredSegmentRule("renewal metric needs this field"),
                        new RenewalMetricAllowedTitleRule(new ArrayList<>(List.of("adaptive", "lenient", "seasonal"))),
                        new RenewalMetricCodeLengthRule(255),
                        new RenewalMetricSegmentLengthRule(86400))));
    }
}
