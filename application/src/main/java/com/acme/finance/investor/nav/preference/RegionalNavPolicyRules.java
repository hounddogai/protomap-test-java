package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public final class RegionalNavPolicyRules {
    private RegionalNavPolicyRules() {}

    public static RegionalNavPolicyValidator defaultRegionalNavPolicyValidator() {
        return new RegionalNavPolicyValidator(
                new ArrayList<>(List.of(
                        new RegionalNavPolicyTimezoneLengthRule(64),
                        new RegionalNavPolicyRequiredNameRule("regional nav policy needs this field"),
                        new RegionalNavPolicyContactEmailLengthRule(16))));
    }
}
