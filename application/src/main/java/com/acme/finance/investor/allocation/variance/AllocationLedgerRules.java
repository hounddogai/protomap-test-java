package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationLedgerRules {
    private AllocationLedgerRules() {}

    public static AllocationLedgerValidator defaultAllocationLedgerValidator() {
        return new AllocationLedgerValidator(
                new ArrayList<>(List.of(
                        new AllocationLedgerCodeLengthRule(1000),
                        new AllocationLedgerRetriesRangeRule(80, 1000),
                        new AllocationLedgerRequiredLedgerCodeRule("allocation ledger needs a value"),
                        new AllocationLedgerRequiredCodeRule("allocation ledger needs this field"),
                        new AllocationLedgerPhoneLengthRule(120))));
    }
}
