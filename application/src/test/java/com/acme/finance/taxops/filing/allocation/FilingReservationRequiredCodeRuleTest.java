package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingReservationRequiredCodeRule rule = new FilingReservationRequiredCodeRule("filing reservation needs this field");
        FilingReservation item = FilingReservations.newFilingReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
