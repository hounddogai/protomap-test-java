package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationThresholdRules {
    private AllocationThresholdRules() {}

    public static AllocationThresholdValidator defaultAllocationThresholdValidator() {
        return new AllocationThresholdValidator(
                new ArrayList<>(List.of(
                        new AllocationThresholdRequiredCodeRule("allocation threshold needs an entry"),
                        new AllocationThresholdRequiredNameRule("allocation threshold needs this field"),
                        new AllocationThresholdRequiredCurrencyRule("allocation threshold needs a value"),
                        new AllocationThresholdCurrencyLengthRule(255),
                        new AllocationThresholdCodeLengthRule(80),
                        new AllocationThresholdRequiredLocaleRule("allocation threshold needs a value"))));
    }
}
