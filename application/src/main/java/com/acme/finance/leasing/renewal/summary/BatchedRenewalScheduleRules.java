package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalScheduleRules {
    private BatchedRenewalScheduleRules() {}

    public static BatchedRenewalScheduleValidator defaultBatchedRenewalScheduleValidator() {
        return new BatchedRenewalScheduleValidator(
                new ArrayList<>(List.of(
                        new BatchedRenewalScheduleBookingDateRangeRule(80, 1000),
                        new BatchedRenewalScheduleCodeLengthRule(3600),
                        new BatchedRenewalSchedulePinnedGuardRule(1000))));
    }
}
