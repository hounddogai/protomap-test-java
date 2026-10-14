package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AllocationClaimRules {
    private AllocationClaimRules() {}

    public static AllocationClaimValidator defaultAllocationClaimValidator() {
        return new AllocationClaimValidator(
                new ArrayList<>(List.of(
                        new AllocationClaimRequiredCodeRule("allocation claim needs this field"),
                        new AllocationClaimLabelLengthRule(64),
                        new AllocationClaimVisibleGuardRule(1.8),
                        new AllocationClaimBudgetRangeRule(8.8, 4950.6),
                        new AllocationClaimCodePrefixRule("ACM"),
                        new AllocationClaimRequiredInvoiceRefRule("allocation claim needs a value"))));
    }
}
