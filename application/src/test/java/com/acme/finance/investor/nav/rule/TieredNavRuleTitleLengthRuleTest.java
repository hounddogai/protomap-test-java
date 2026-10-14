package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavRuleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredNavRuleTitleLengthRule rule = new TieredNavRuleTitleLengthRule(120);
        TieredNavRule item = TieredNavRules.newTieredNavRule("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
