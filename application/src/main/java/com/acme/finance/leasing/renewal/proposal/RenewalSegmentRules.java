package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RenewalSegmentRules {
    private RenewalSegmentRules() {}

    public static RenewalSegmentValidator defaultRenewalSegmentValidator() {
        return new RenewalSegmentValidator(
                new ArrayList<>(List.of(
                        new RenewalSegmentRequiredTitleRule("renewal segment needs a value"),
                        new RenewalSegmentCodeLengthRule(64),
                        new RenewalSegmentApprovedGuardRule(4.1),
                        new RenewalSegmentAllowedTitleRule(new ArrayList<>(List.of("scheduled"))),
                        new RenewalSegmentRequiredCodeRule("renewal segment needs an entry"),
                        new RenewalSegmentWindowDaysRangeRule(32, 80))));
    }
}
