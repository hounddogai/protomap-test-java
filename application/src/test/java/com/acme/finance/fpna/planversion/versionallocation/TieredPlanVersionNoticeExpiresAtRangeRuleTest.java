package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        TieredPlanVersionNoticeExpiresAtRangeRule rule = new TieredPlanVersionNoticeExpiresAtRangeRule(16, 86400);
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
