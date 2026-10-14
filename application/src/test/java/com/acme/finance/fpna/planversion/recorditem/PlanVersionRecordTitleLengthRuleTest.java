package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionRecordTitleLengthRule rule = new PlanVersionRecordTitleLengthRule(16);
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
