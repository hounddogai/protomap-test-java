package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalLeaseMilestoneCodeLengthRule rule = new GlobalLeaseMilestoneCodeLengthRule(3600);
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
