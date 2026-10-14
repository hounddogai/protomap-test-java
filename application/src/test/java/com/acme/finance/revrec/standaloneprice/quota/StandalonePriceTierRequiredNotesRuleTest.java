package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceTierRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        StandalonePriceTierRequiredNotesRule rule = new StandalonePriceTierRequiredNotesRule("standalone price tier needs this field");
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
