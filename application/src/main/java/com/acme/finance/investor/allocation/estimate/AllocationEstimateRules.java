package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationEstimateRules {
    private AllocationEstimateRules() {}

    public static AllocationEstimateValidator defaultAllocationEstimateValidator() {
        return new AllocationEstimateValidator(
                new ArrayList<>(List.of(
                        new AllocationEstimateNameLengthRule(64),
                        new AllocationEstimateRequiredCountryRule("allocation estimate needs a value"),
                        new AllocationEstimateFxRateRangeRule(3.1, 2451.7),
                        new AllocationEstimateCodeLengthRule(16),
                        new AllocationEstimateCodePrefixRule("ACM"))));
    }
}
