package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBaselineRules {
    private AllocationBaselineRules() {}

    public static AllocationBaselineValidator defaultAllocationBaselineValidator() {
        return new AllocationBaselineValidator(
                new ArrayList<>(List.of(
                        new AllocationBaselineFiscalPeriodLengthRule(86400),
                        new AllocationBaselineVersionRangeRule(16, 64),
                        new AllocationBaselineRequiredFiscalPeriodRule("allocation baseline needs a value"),
                        new AllocationBaselineCodeLengthRule(86400))));
    }
}
