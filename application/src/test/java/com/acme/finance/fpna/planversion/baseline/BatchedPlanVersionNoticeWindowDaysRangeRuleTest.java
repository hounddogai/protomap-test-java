package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        BatchedPlanVersionNoticeWindowDaysRangeRule rule = new BatchedPlanVersionNoticeWindowDaysRangeRule(120, 120);
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
