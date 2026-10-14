package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseExceptionRules {
    private GlobalLeaseExceptionRules() {}

    public static GlobalLeaseExceptionValidator defaultGlobalLeaseExceptionValidator() {
        return new GlobalLeaseExceptionValidator(
                new ArrayList<>(List.of(
                        new GlobalLeaseExceptionTitleLengthRule(120),
                        new GlobalLeaseExceptionSegmentLengthRule(16),
                        new GlobalLeaseExceptionRequiredCodeRule("global lease exception needs this field"),
                        new GlobalLeaseExceptionApprovedGuardRule(5.1),
                        new GlobalLeaseExceptionValueDateRangeRule(32, 64))));
    }
}
