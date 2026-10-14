package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAllocationLedgerRules {
    private DefaultAllocationLedgerRules() {}

    public static DefaultAllocationLedgerValidator defaultDefaultAllocationLedgerValidator() {
        return new DefaultAllocationLedgerValidator(
                new ArrayList<>(List.of(
                        new DefaultAllocationLedgerRequiredOwnerIdRule("default allocation ledger needs an entry"),
                        new DefaultAllocationLedgerRequiredCodeRule("default allocation ledger needs an entry"),
                        new DefaultAllocationLedgerThresholdRangeRule(2.8, 691.8),
                        new DefaultAllocationLedgerAllowedExternalRefRule(new ArrayList<>(List.of("lenient", "scheduled"))),
                        new DefaultAllocationLedgerCreatedAtRangeRule(16, 1000))));
    }
}
