package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationExceptionRules {
    private AllocationExceptionRules() {}

    public static AllocationExceptionValidator defaultAllocationExceptionValidator() {
        return new AllocationExceptionValidator(
                new ArrayList<>(List.of(
                        new AllocationExceptionCountryLengthRule(16),
                        new AllocationExceptionRequiredCountryRule("allocation exception needs a value"),
                        new AllocationExceptionNameLengthRule(1000),
                        new AllocationExceptionCodePrefixRule("OPS"))));
    }
}
