package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAllocationPolicyRules {
    private DefaultAllocationPolicyRules() {}

    public static DefaultAllocationPolicyValidator defaultDefaultAllocationPolicyValidator() {
        return new DefaultAllocationPolicyValidator(
                new ArrayList<>(List.of(
                        new DefaultAllocationPolicyRequiredCodeRule("default allocation policy needs an entry"),
                        new DefaultAllocationPolicyRequiredTitleRule("default allocation policy needs a value"),
                        new DefaultAllocationPolicyRequiredChecksumRule("default allocation policy needs an entry"))));
    }
}
