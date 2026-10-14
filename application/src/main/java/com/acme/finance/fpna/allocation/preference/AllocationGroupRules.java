package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public final class AllocationGroupRules {
    private AllocationGroupRules() {}

    public static AllocationGroupValidator defaultAllocationGroupValidator() {
        return new AllocationGroupValidator(
                new ArrayList<>(List.of(
                        new AllocationGroupRequiredCodeRule("allocation group needs an entry"),
                        new AllocationGroupCodePrefixRule("X"),
                        new AllocationGroupSequenceRangeRule(120, 3600),
                        new AllocationGroupTitleLengthRule(80))));
    }
}
