package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledLeaseScheduleRules {
    private ScheduledLeaseScheduleRules() {}

    public static ScheduledLeaseScheduleValidator defaultScheduledLeaseScheduleValidator() {
        return new ScheduledLeaseScheduleValidator(
                new ArrayList<>(List.of(
                        new ScheduledLeaseScheduleNameLengthRule(16),
                        new ScheduledLeaseScheduleCategoryLengthRule(16),
                        new ScheduledLeaseScheduleRequiredFiscalPeriodRule("scheduled lease schedule needs a value"),
                        new ScheduledLeaseScheduleRequiredCodeRule("scheduled lease schedule needs a value"),
                        new ScheduledLeaseScheduleExposureRangeRule(0.6, 2560.9))));
    }
}
