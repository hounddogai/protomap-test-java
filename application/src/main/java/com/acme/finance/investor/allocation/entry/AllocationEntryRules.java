package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public final class AllocationEntryRules {
    private AllocationEntryRules() {}

    public static AllocationEntryValidator defaultAllocationEntryValidator() {
        return new AllocationEntryValidator(
                new ArrayList<>(List.of(
                        new AllocationEntryBudgetRangeRule(0.2, 2119.4),
                        new AllocationEntryRequiredNameRule("allocation entry needs an entry"),
                        new AllocationEntryCeilingRangeRule(9.0, 4000.2),
                        new AllocationEntryCodePrefixRule("REF"),
                        new AllocationEntryRequiredCodeRule("allocation entry needs this field"),
                        new AllocationEntryCategoryLengthRule(120))));
    }
}
