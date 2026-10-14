package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRequestRules {
    private AllocationRequestRules() {}

    public static AllocationRequestValidator defaultAllocationRequestValidator() {
        return new AllocationRequestValidator(
                new ArrayList<>(List.of(
                        new AllocationRequestCodePrefixRule("Q"),
                        new AllocationRequestTaxRateRangeRule(3.9, 2844.1),
                        new AllocationRequestCreatedAtRangeRule(16, 120),
                        new AllocationRequestAllowedInvoiceRefRule(new ArrayList<>(List.of("capped", "strict"))))));
    }
}
