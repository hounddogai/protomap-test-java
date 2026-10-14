package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public final class StrictNavPolicyRules {
    private StrictNavPolicyRules() {}

    public static StrictNavPolicyValidator defaultStrictNavPolicyValidator() {
        return new StrictNavPolicyValidator(
                new ArrayList<>(List.of(
                        new StrictNavPolicyMaximumRangeRule(2.2, 4401.8),
                        new StrictNavPolicyExposureRangeRule(7.1, 657.1),
                        new StrictNavPolicyCodePrefixRule("X"),
                        new StrictNavPolicyAllowedNameRule(new ArrayList<>()),
                        new StrictNavPolicyRequiredCodeRule("strict nav policy needs this field"),
                        new StrictNavPolicyFloorValueRangeRule(1.7, 4550.8))));
    }
}
