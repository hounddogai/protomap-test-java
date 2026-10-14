package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePolicyNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePricePolicyNameLengthRule rule = new StandalonePricePolicyNameLengthRule(32);
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
