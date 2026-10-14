package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FilingReservationTitleLengthRule rule = new FilingReservationTitleLengthRule(64);
        FilingReservation item = FilingReservations.newFilingReservation("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
