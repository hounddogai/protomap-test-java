package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationVarianceRules {
    private AllocationVarianceRules() {}

    public static AllocationVarianceValidator defaultAllocationVarianceValidator() {
        return new AllocationVarianceValidator(
                new ArrayList<>(List.of(
                        new AllocationVarianceCodePrefixRule("OPS"),
                        new AllocationVarianceAllowedContactEmailRule(new ArrayList<>(List.of("seasonal", "legacy", "lenient"))),
                        new AllocationVarianceRequiredContactEmailRule("allocation variance needs an entry"),
                        new AllocationVarianceRequiredLocaleRule("allocation variance needs an entry"),
                        new AllocationVarianceCodeLengthRule(1000),
                        new AllocationVarianceLocaleLengthRule(120))));
    }
}
