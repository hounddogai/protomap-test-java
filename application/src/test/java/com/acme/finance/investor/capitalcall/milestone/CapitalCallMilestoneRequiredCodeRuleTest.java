package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallMilestoneRequiredCodeRule rule = new CapitalCallMilestoneRequiredCodeRule("capital call milestone needs an entry");
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
