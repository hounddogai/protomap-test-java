package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public final class PendingAllocationProposalRules {
    private PendingAllocationProposalRules() {}

    public static PendingAllocationProposalValidator defaultPendingAllocationProposalValidator() {
        return new PendingAllocationProposalValidator(
                new ArrayList<>(List.of(
                        new PendingAllocationProposalRequiredCurrencyRule("pending allocation proposal needs this field"),
                        new PendingAllocationProposalExternalRefLengthRule(16),
                        new PendingAllocationProposalCodePrefixRule("OPS"),
                        new PendingAllocationProposalAllowedOwnerIdRule(new ArrayList<>(List.of("primary", "batched"))))));
    }
}
