package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class AllocationTemplateRules {
    private AllocationTemplateRules() {}

    public static AllocationTemplateValidator defaultAllocationTemplateValidator() {
        return new AllocationTemplateValidator(
                new ArrayList<>(List.of(
                        new AllocationTemplateAllowedCodeRule(new ArrayList<>(List.of("scheduled"))),
                        new AllocationTemplateRequiredTitleRule("allocation template needs this field"),
                        new AllocationTemplateQuantityRangeRule(32, 64),
                        new AllocationTemplateCodeLengthRule(16),
                        new AllocationTemplateRequiredEntityCodeRule("allocation template needs an entry"),
                        new AllocationTemplateSegmentLengthRule(1000))));
    }
}
