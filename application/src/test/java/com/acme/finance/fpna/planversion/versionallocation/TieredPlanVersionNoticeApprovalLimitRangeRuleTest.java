package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredPlanVersionNoticeApprovalLimitRangeRule rule = new TieredPlanVersionNoticeApprovalLimitRangeRule(7.1, 1564.3);
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("x", "y");
        item.setApprovalLimit(1565.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
