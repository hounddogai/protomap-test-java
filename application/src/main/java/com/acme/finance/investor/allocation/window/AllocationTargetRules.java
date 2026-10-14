package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class AllocationTargetRules {
    private AllocationTargetRules() {}

    public static AllocationTargetValidator defaultAllocationTargetValidator() {
        return new AllocationTargetValidator(
                new ArrayList<>(List.of(
                        new AllocationTargetRequiredNameRule("allocation target needs this field"),
                        new AllocationTargetCodePrefixRule("X"),
                        new AllocationTargetRequiredLabelRule("allocation target needs an entry"),
                        new AllocationTargetRequiredCodeRule("allocation target needs this field"))));
    }
}
