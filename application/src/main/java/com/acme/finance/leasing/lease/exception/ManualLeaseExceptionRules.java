package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseExceptionRules {
    private ManualLeaseExceptionRules() {}

    public static ManualLeaseExceptionValidator defaultManualLeaseExceptionValidator() {
        return new ManualLeaseExceptionValidator(
                new ArrayList<>(List.of(
                        new ManualLeaseExceptionStartsAtRangeRule(16, 1000),
                        new ManualLeaseExceptionRequiredTitleRule("manual lease exception needs a value"),
                        new ManualLeaseExceptionArchivedGuardRule(16),
                        new ManualLeaseExceptionTimezoneLengthRule(255),
                        new ManualLeaseExceptionExternalRefLengthRule(80))));
    }
}
