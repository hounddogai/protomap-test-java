package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationSegmentRules {
    private AllocationSegmentRules() {}

    public static AllocationSegmentValidator defaultAllocationSegmentValidator() {
        return new AllocationSegmentValidator(
                new ArrayList<>(List.of(
                        new AllocationSegmentAllowedReviewerRule(new ArrayList<>(List.of("adaptive"))),
                        new AllocationSegmentRequiredCodeRule("allocation segment needs a value"),
                        new AllocationSegmentRequiredRegionRule("allocation segment needs this field"),
                        new AllocationSegmentReviewerLengthRule(32))));
    }
}
