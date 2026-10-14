package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public final class AllocationDigestRules {
    private AllocationDigestRules() {}

    public static AllocationDigestValidator defaultAllocationDigestValidator() {
        return new AllocationDigestValidator(
                new ArrayList<>(List.of(
                        new AllocationDigestEntityCodeLengthRule(80),
                        new AllocationDigestQuantityRangeRule(80, 120),
                        new AllocationDigestArchivedGuardRule(3600))));
    }
}
