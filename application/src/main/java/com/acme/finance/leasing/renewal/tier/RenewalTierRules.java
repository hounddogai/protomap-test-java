package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalTierRules {
    private RenewalTierRules() {}

    public static RenewalTierValidator defaultRenewalTierValidator() {
        return new RenewalTierValidator(
                new ArrayList<>(List.of(
                        new RenewalTierRequiredGlAccountRule("renewal tier needs this field"),
                        new RenewalTierRequiredCodeRule("renewal tier needs an entry"),
                        new RenewalTierCodePrefixRule("X"),
                        new RenewalTierAllowedLabelRule(new ArrayList<>(List.of("rolling", "global"))),
                        new RenewalTierRevisionRangeRule(80, 1000))));
    }
}
