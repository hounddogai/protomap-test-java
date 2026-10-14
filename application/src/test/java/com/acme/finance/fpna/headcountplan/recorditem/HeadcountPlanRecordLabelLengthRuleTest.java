package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanRecordLabelLengthRule rule = new HeadcountPlanRecordLabelLengthRule(32);
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
