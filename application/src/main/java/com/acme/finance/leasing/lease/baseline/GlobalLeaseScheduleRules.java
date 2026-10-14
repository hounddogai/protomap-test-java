package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseScheduleRules {
    private GlobalLeaseScheduleRules() {}

    public static GlobalLeaseScheduleValidator defaultGlobalLeaseScheduleValidator() {
        return new GlobalLeaseScheduleValidator(
                new ArrayList<>(List.of(
                        new GlobalLeaseScheduleApprovedGuardRule(3.1),
                        new GlobalLeaseScheduleRequiredContactEmailRule("global lease schedule needs this field"),
                        new GlobalLeaseScheduleFxRateRangeRule(8.6, 2955.8))));
    }
}
