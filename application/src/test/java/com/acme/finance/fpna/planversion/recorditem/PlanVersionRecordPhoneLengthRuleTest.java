package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRecordPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PlanVersionRecordPhoneLengthRule rule = new PlanVersionRecordPhoneLengthRule(255);
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
