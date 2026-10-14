package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackHeadcountPlanSnapshotRequiredNameRule rule = new FallbackHeadcountPlanSnapshotRequiredNameRule("fallback headcount plan snapshot needs a value");
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
