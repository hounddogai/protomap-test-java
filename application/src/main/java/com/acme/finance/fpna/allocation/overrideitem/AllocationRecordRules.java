package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRecordRules {
    private AllocationRecordRules() {}

    public static AllocationRecordValidator defaultAllocationRecordValidator() {
        return new AllocationRecordValidator(
                new ArrayList<>(List.of(
                        new AllocationRecordRequiredFiscalPeriodRule("allocation record needs an entry"),
                        new AllocationRecordRequiredTitleRule("allocation record needs a value"),
                        new AllocationRecordRequiredLedgerCodeRule("allocation record needs this field"),
                        new AllocationRecordCodePrefixRule("X"),
                        new AllocationRecordRequiredCodeRule("allocation record needs this field"))));
    }
}
