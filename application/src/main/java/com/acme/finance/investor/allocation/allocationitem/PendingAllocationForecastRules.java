package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public final class PendingAllocationForecastRules {
    private PendingAllocationForecastRules() {}

    public static PendingAllocationForecastValidator defaultPendingAllocationForecastValidator() {
        return new PendingAllocationForecastValidator(
                new ArrayList<>(List.of(
                        new PendingAllocationForecastRequiredLabelRule("pending allocation forecast needs an entry"),
                        new PendingAllocationForecastAllowedLabelRule(new ArrayList<>(List.of("legacy", "manual", "seasonal"))),
                        new PendingAllocationForecastStartsAtRangeRule(120, 1000),
                        new PendingAllocationForecastLabelLengthRule(1000),
                        new PendingAllocationForecastRequiredCodeRule("pending allocation forecast needs an entry"),
                        new PendingAllocationForecastApprovedGuardRule(6.1))));
    }
}
