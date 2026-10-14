package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDriverTierLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DefaultDriverTierLimitRangeRule rule = new DefaultDriverTierLimitRangeRule(16, 32);
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("x", "y");
        item.setLimit(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
