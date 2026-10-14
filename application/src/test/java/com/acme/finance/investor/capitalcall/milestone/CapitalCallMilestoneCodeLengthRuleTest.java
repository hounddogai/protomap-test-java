package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallMilestoneCodeLengthRule rule = new CapitalCallMilestoneCodeLengthRule(16);
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
