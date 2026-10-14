package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPoolRuleRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        PendingPoolRuleRevisionRangeRule rule = new PendingPoolRuleRevisionRangeRule(255, 3600);
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
