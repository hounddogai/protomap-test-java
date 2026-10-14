package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryConsolidationReservationRequiredCodeRule rule = new PrimaryConsolidationReservationRequiredCodeRule("primary consolidation reservation needs an entry");
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
