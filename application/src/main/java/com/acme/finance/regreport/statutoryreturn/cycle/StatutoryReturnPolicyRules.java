package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnPolicyRules {
    private StatutoryReturnPolicyRules() {}

    public static StatutoryReturnPolicyValidator defaultStatutoryReturnPolicyValidator() {
        return new StatutoryReturnPolicyValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnPolicyChecksumLengthRule(80),
                        new StatutoryReturnPolicyRequiredCodeRule("statutory return policy needs an entry"),
                        new StatutoryReturnPolicyAllowedChecksumRule(new ArrayList<>(List.of("adaptive"))),
                        new StatutoryReturnPolicyMarginRangeRule(6.6, 3418.4),
                        new StatutoryReturnPolicyCeilingRangeRule(9.9, 3799.4))));
    }
}
