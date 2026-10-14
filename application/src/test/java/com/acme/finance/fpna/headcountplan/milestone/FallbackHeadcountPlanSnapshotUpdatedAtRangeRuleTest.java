package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        FallbackHeadcountPlanSnapshotUpdatedAtRangeRule rule = new FallbackHeadcountPlanSnapshotUpdatedAtRangeRule(16, 255);
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
