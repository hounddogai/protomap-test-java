package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePriceRuleRequiredCodeRule rule = new StandalonePriceRuleRequiredCodeRule("standalone price rule needs a value");
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
