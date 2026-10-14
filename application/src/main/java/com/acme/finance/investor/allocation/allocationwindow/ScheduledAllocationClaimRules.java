package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAllocationClaimRules {
    private ScheduledAllocationClaimRules() {}

    public static ScheduledAllocationClaimValidator defaultScheduledAllocationClaimValidator() {
        return new ScheduledAllocationClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduledAllocationClaimLedgerCodeLengthRule(3600),
                        new ScheduledAllocationClaimRequiredLedgerCodeRule("scheduled allocation claim needs this field"),
                        new ScheduledAllocationClaimCapacityRangeRule(64, 3600),
                        new ScheduledAllocationClaimMaximumRangeRule(9.8, 1125.3),
                        new ScheduledAllocationClaimCodeLengthRule(16),
                        new ScheduledAllocationClaimSourceLengthRule(32))));
    }
}
