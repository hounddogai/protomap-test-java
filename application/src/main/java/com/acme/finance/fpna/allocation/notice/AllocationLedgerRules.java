package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public final class AllocationLedgerRules {
    private AllocationLedgerRules() {}

    public static AllocationLedgerValidator defaultAllocationLedgerValidator() {
        return new AllocationLedgerValidator(
                new ArrayList<>(List.of(
                        new AllocationLedgerTitleLengthRule(16),
                        new AllocationLedgerCodeLengthRule(3600),
                        new AllocationLedgerInterestRateRangeRule(9.5, 1728.6),
                        new AllocationLedgerRequiredNotesRule("allocation ledger needs this field"),
                        new AllocationLedgerAllowedLabelRule(new ArrayList<>(List.of("capped"))))));
    }
}
