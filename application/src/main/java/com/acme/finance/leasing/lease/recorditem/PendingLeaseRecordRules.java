package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PendingLeaseRecordRules {
    private PendingLeaseRecordRules() {}

    public static PendingLeaseRecordValidator defaultPendingLeaseRecordValidator() {
        return new PendingLeaseRecordValidator(
                new ArrayList<>(List.of(
                        new PendingLeaseRecordWindowDaysRangeRule(32, 32),
                        new PendingLeaseRecordTitleLengthRule(16),
                        new PendingLeaseRecordCreatedAtRangeRule(80, 120),
                        new PendingLeaseRecordCodePrefixRule("Q"),
                        new PendingLeaseRecordCodeLengthRule(86400))));
    }
}
