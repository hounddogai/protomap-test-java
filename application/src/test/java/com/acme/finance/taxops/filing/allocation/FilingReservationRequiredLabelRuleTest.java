package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingReservationRequiredLabelRule rule = new FilingReservationRequiredLabelRule("filing reservation needs this field");
        FilingReservation item = FilingReservations.newFilingReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
