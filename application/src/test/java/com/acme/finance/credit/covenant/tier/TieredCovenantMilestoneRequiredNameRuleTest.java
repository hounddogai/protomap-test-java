package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredCovenantMilestoneRequiredNameRule rule = new TieredCovenantMilestoneRequiredNameRule("tiered covenant milestone needs this field");
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
