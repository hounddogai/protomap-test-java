package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class LeaseWindowRules {
    private LeaseWindowRules() {}

    public static LeaseWindowValidator defaultLeaseWindowValidator() {
        return new LeaseWindowValidator(
                new ArrayList<>(List.of(
                        new LeaseWindowCurrencyLengthRule(255),
                        new LeaseWindowExposureRangeRule(1.1, 4620.7),
                        new LeaseWindowCodePrefixRule("REF"),
                        new LeaseWindowPriorityRangeRule(16, 255),
                        new LeaseWindowAllowedCodeRule(new ArrayList<>(List.of("primary", "strict"))),
                        new LeaseWindowNameLengthRule(64))));
    }
}
