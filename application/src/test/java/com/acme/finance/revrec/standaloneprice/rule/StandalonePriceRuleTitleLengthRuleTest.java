package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceRuleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StandalonePriceRuleTitleLengthRule rule = new StandalonePriceRuleTitleLengthRule(120);
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
