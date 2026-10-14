package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredConsolidationRuleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TieredConsolidationRuleChannelLengthRule rule = new TieredConsolidationRuleChannelLengthRule(3600);
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
