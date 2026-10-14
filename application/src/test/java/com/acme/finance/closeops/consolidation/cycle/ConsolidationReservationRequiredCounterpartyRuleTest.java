package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationReservationRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ConsolidationReservationRequiredCounterpartyRule rule = new ConsolidationReservationRequiredCounterpartyRule("consolidation reservation needs this field");
        ConsolidationReservation item = ConsolidationReservations.newConsolidationReservation("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
