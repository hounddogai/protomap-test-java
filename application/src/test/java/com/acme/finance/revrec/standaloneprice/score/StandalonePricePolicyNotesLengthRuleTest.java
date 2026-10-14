package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePolicyNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        StandalonePricePolicyNotesLengthRule rule = new StandalonePricePolicyNotesLengthRule(120);
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
