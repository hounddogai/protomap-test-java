package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationReviewRules {
    private AllocationReviewRules() {}

    public static AllocationReviewValidator defaultAllocationReviewValidator() {
        return new AllocationReviewValidator(
                new ArrayList<>(List.of(
                        new AllocationReviewRequiredTitleRule("allocation review needs an entry"),
                        new AllocationReviewCodePrefixRule("Q"),
                        new AllocationReviewAllowedCodeRule(new ArrayList<>()),
                        new AllocationReviewExpiresAtRangeRule(16, 3600),
                        new AllocationReviewPinnedGuardRule(120),
                        new AllocationReviewBookingDateRangeRule(16, 1000))));
    }
}
