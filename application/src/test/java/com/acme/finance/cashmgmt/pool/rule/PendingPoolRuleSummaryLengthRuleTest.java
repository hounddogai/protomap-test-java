package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPoolRuleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        PendingPoolRuleSummaryLengthRule rule = new PendingPoolRuleSummaryLengthRule(80);
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
