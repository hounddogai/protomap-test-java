package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AllocationManifestRules {
    private AllocationManifestRules() {}

    public static AllocationManifestValidator defaultAllocationManifestValidator() {
        return new AllocationManifestValidator(
                new ArrayList<>(List.of(
                        new AllocationManifestCodePrefixRule("ACM"),
                        new AllocationManifestRevisionRangeRule(120, 3600),
                        new AllocationManifestReviewerLengthRule(32),
                        new AllocationManifestRequiredCodeRule("allocation manifest needs an entry"),
                        new AllocationManifestRequiredSummaryRule("allocation manifest needs an entry"),
                        new AllocationManifestAmountRangeRule(6.4, 3343.0))));
    }
}
