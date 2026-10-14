package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StandalonePricePolicyRequiredNameRule rule = new StandalonePricePolicyRequiredNameRule("standalone price policy needs a value");
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
