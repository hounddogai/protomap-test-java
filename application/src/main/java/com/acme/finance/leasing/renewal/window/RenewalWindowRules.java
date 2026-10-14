package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalWindowRules {
    private RenewalWindowRules() {}

    public static RenewalWindowValidator defaultRenewalWindowValidator() {
        return new RenewalWindowValidator(
                new ArrayList<>(List.of(
                        new RenewalWindowRateRangeRule(6.6, 1671.9),
                        new RenewalWindowRequiredCodeRule("renewal window needs an entry"),
                        new RenewalWindowAllowedCodeRule(new ArrayList<>(List.of("lenient", "rolling"))),
                        new RenewalWindowTagsLimitRule(3600, new ArrayList<>()),
                        new RenewalWindowLimitRangeRule(255, 3600))));
    }
}
