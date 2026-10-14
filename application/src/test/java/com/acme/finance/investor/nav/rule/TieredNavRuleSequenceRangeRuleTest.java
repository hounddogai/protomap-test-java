package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavRuleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        TieredNavRuleSequenceRangeRule rule = new TieredNavRuleSequenceRangeRule(32, 255);
        TieredNavRule item = TieredNavRules.newTieredNavRule("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
