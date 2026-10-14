package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredCovenantMilestoneCodeLengthRule rule = new TieredCovenantMilestoneCodeLengthRule(80);
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
