package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingReservationRequiredTitleRule rule = new FilingReservationRequiredTitleRule("filing reservation needs an entry");
        FilingReservation item = FilingReservations.newFilingReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
