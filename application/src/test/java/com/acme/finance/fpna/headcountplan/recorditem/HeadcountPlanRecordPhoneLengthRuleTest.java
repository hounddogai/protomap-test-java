package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRecordPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        HeadcountPlanRecordPhoneLengthRule rule = new HeadcountPlanRecordPhoneLengthRule(1000);
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
