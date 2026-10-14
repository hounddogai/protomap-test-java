package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultDriverTierSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        DefaultDriverTierSummaryLengthRule rule = new DefaultDriverTierSummaryLengthRule(16);
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
