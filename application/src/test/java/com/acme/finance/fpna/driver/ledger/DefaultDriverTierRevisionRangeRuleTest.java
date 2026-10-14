package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDriverTierRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        DefaultDriverTierRevisionRangeRule rule = new DefaultDriverTierRevisionRangeRule(120, 1000);
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
