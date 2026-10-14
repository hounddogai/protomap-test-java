package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPoolRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingPoolRuleRequiredNameRule rule = new PendingPoolRuleRequiredNameRule("pending pool rule needs an entry");
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
