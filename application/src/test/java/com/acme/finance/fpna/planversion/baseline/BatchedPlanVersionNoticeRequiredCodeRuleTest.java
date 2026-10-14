package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedPlanVersionNoticeRequiredCodeRule rule = new BatchedPlanVersionNoticeRequiredCodeRule("batched plan version notice needs this field");
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
