package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAllocationDraftRules {
    private FallbackAllocationDraftRules() {}

    public static FallbackAllocationDraftValidator defaultFallbackAllocationDraftValidator() {
        return new FallbackAllocationDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackAllocationDraftTitleLengthRule(1000),
                        new FallbackAllocationDraftCeilingRangeRule(9.0, 2822.6),
                        new FallbackAllocationDraftRequiredTitleRule("fallback allocation draft needs an entry"))));
    }
}
