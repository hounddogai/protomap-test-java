package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        SeasonalExposureReservationRequiredNotesRule rule = new SeasonalExposureReservationRequiredNotesRule("seasonal exposure reservation needs an entry");
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
