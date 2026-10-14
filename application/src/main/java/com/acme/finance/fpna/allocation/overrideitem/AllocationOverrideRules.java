package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationOverrideRules {
    private AllocationOverrideRules() {}

    public static AllocationOverrideValidator defaultAllocationOverrideValidator() {
        return new AllocationOverrideValidator(
                new ArrayList<>(List.of(
                        new AllocationOverrideRegionLengthRule(64),
                        new AllocationOverrideLabelLengthRule(255),
                        new AllocationOverrideContactEmailLengthRule(64),
                        new AllocationOverrideExposureRangeRule(1.0, 3574.2))));
    }
}
