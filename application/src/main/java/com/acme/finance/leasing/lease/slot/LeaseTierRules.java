package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class LeaseTierRules {
    private LeaseTierRules() {}

    public static LeaseTierValidator defaultLeaseTierValidator() {
        return new LeaseTierValidator(
                new ArrayList<>(List.of(
                        new LeaseTierTagsLimitRule(64, new ArrayList<>(List.of("strict", "legacy"))),
                        new LeaseTierCreatedAtRangeRule(64, 80),
                        new LeaseTierLabelLengthRule(86400),
                        new LeaseTierCodePrefixRule("X"),
                        new LeaseTierInterestRateRangeRule(4.5, 4591.1))));
    }
}
