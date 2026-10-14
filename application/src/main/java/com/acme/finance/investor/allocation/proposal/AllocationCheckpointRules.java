package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AllocationCheckpointRules {
    private AllocationCheckpointRules() {}

    public static AllocationCheckpointValidator defaultAllocationCheckpointValidator() {
        return new AllocationCheckpointValidator(
                new ArrayList<>(List.of(
                        new AllocationCheckpointLedgerCodeLengthRule(64),
                        new AllocationCheckpointVisibleGuardRule(64),
                        new AllocationCheckpointRequiredCodeRule("allocation checkpoint needs a value"),
                        new AllocationCheckpointRegionLengthRule(86400),
                        new AllocationCheckpointRequiredLedgerCodeRule("allocation checkpoint needs a value"))));
    }
}
