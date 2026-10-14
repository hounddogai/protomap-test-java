package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachEntryRules {
    private PolicyBreachEntryRules() {}

    public static PolicyBreachEntryValidator defaultPolicyBreachEntryValidator() {
        return new PolicyBreachEntryValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachEntryCodePrefixRule("X"),
                        new PolicyBreachEntryLocaleLengthRule(80),
                        new PolicyBreachEntryLabelLengthRule(80))));
    }
}
