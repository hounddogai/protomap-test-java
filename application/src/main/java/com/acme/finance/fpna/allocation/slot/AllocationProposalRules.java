package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public final class AllocationProposalRules {
    private AllocationProposalRules() {}

    public static AllocationProposalValidator defaultAllocationProposalValidator() {
        return new AllocationProposalValidator(
                new ArrayList<>(List.of(
                        new AllocationProposalRequiredCodeRule("allocation proposal needs an entry"),
                        new AllocationProposalVersionRangeRule(32, 86400),
                        new AllocationProposalInvoiceRefLengthRule(64),
                        new AllocationProposalNameLengthRule(16))));
    }
}
