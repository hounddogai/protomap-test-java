package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanSnapshotRules {
    private FallbackHeadcountPlanSnapshotRules() {}

    public static FallbackHeadcountPlanSnapshotValidator defaultFallbackHeadcountPlanSnapshotValidator() {
        return new FallbackHeadcountPlanSnapshotValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanSnapshotUpdatedAtRangeRule(80, 120),
                        new FallbackHeadcountPlanSnapshotRequiredNameRule("fallback headcount plan snapshot needs an entry"),
                        new FallbackHeadcountPlanSnapshotRetriesRangeRule(32, 64),
                        new FallbackHeadcountPlanSnapshotAllowedCodeRule(new ArrayList<>(List.of("default", "batched"))))));
    }
}
