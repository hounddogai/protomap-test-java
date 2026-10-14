package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        StrictLeaseMilestoneEntityCodeLengthRule rule = new StrictLeaseMilestoneEntityCodeLengthRule(80);
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
