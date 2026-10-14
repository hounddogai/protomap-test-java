package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallMilestoneRequiredLabelRule rule = new CapitalCallMilestoneRequiredLabelRule("capital call milestone needs an entry");
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
