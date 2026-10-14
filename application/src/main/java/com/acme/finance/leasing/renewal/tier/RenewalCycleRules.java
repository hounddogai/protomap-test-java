package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalCycleRules {
    private RenewalCycleRules() {}

    public static RenewalCycleValidator defaultRenewalCycleValidator() {
        return new RenewalCycleValidator(
                new ArrayList<>(List.of(
                        new RenewalCycleRequiredCodeRule("renewal cycle needs an entry"),
                        new RenewalCycleAllowedCodeRule(new ArrayList<>()),
                        new RenewalCycleCodePrefixRule("ACM"),
                        new RenewalCycleCodeLengthRule(16))));
    }
}
