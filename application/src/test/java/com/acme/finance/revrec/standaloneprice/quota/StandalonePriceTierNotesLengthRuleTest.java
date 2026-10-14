package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceTierNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        StandalonePriceTierNotesLengthRule rule = new StandalonePriceTierNotesLengthRule(32);
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("x", "y");
        item.setNotes("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
