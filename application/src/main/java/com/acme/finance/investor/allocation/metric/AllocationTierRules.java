package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public final class AllocationTierRules {
    private AllocationTierRules() {}

    public static AllocationTierValidator defaultAllocationTierValidator() {
        return new AllocationTierValidator(
                new ArrayList<>(List.of(
                        new AllocationTierRequiredInvoiceRefRule("allocation tier needs an entry"),
                        new AllocationTierRequiredLabelRule("allocation tier needs an entry"),
                        new AllocationTierCodePrefixRule("Q"),
                        new AllocationTierLabelLengthRule(1000),
                        new AllocationTierGlAccountLengthRule(32))));
    }
}
