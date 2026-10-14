package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredConsolidationRuleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TieredConsolidationRuleRequiredChannelRule rule = new TieredConsolidationRuleRequiredChannelRule("tiered consolidation rule needs this field");
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
