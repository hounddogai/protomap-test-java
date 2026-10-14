package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationReservationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ConsolidationReservationRequiredNotesRule rule = new ConsolidationReservationRequiredNotesRule("consolidation reservation needs this field");
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
