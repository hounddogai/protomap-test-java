package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanRecordRequiredCodeRule rule = new HeadcountPlanRecordRequiredCodeRule("headcount plan record needs an entry");
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
