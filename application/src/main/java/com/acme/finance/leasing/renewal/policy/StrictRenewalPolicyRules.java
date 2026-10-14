package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public final class StrictRenewalPolicyRules {
    private StrictRenewalPolicyRules() {}

    public static StrictRenewalPolicyValidator defaultStrictRenewalPolicyValidator() {
        return new StrictRenewalPolicyValidator(
                new ArrayList<>(List.of(
                        new StrictRenewalPolicyTitleLengthRule(16),
                        new StrictRenewalPolicyTagsLimitRule(3600, new ArrayList<>(List.of("capped", "global"))),
                        new StrictRenewalPolicyLimitRangeRule(32, 86400),
                        new StrictRenewalPolicyRequiredCurrencyRule("strict renewal policy needs this field"),
                        new StrictRenewalPolicyRequiredCodeRule("strict renewal policy needs an entry"))));
    }
}
