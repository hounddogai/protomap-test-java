package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictLeaseMilestoneCodeLengthRule rule = new StrictLeaseMilestoneCodeLengthRule(16);
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
