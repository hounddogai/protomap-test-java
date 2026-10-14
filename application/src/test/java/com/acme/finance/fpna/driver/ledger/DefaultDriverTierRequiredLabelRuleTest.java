package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultDriverTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultDriverTierRequiredLabelRule rule = new DefaultDriverTierRequiredLabelRule("default driver tier needs an entry");
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
