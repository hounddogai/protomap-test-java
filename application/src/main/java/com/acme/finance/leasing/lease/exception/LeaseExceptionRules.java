package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public final class LeaseExceptionRules {
    private LeaseExceptionRules() {}

    public static LeaseExceptionValidator defaultLeaseExceptionValidator() {
        return new LeaseExceptionValidator(
                new ArrayList<>(List.of(
                        new LeaseExceptionAllowedGlAccountRule(new ArrayList<>(List.of("manual", "batched"))),
                        new LeaseExceptionTitleLengthRule(16),
                        new LeaseExceptionCodePrefixRule("ACM"),
                        new LeaseExceptionAttemptsRangeRule(120, 255),
                        new LeaseExceptionRequiredCodeRule("lease exception needs this field"))));
    }
}
