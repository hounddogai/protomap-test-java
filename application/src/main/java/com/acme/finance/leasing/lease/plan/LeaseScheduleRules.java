package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class LeaseScheduleRules {
    private LeaseScheduleRules() {}

    public static LeaseScheduleValidator defaultLeaseScheduleValidator() {
        return new LeaseScheduleValidator(
                new ArrayList<>(List.of(
                        new LeaseScheduleCodeLengthRule(86400),
                        new LeaseScheduleReviewerLengthRule(255),
                        new LeaseScheduleRequiredCodeRule("lease schedule needs an entry"),
                        new LeaseScheduleGlAccountLengthRule(1000))));
    }
}
