package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationReservationRules {
    private AllocationReservationRules() {}

    public static AllocationReservationValidator defaultAllocationReservationValidator() {
        return new AllocationReservationValidator(
                new ArrayList<>(List.of(
                        new AllocationReservationCodeLengthRule(16),
                        new AllocationReservationRequiredCodeRule("allocation reservation needs an entry"),
                        new AllocationReservationTitleLengthRule(1000),
                        new AllocationReservationCostRangeRule(1.1, 3977.4),
                        new AllocationReservationFiscalPeriodLengthRule(255))));
    }
}
