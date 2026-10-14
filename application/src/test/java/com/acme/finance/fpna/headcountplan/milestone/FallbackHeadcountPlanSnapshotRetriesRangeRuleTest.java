package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        FallbackHeadcountPlanSnapshotRetriesRangeRule rule = new FallbackHeadcountPlanSnapshotRetriesRangeRule(120, 86400);
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
