package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        CappedSpendLimitReservationRequiredRegionRule rule = new CappedSpendLimitReservationRequiredRegionRule("capped spend limit reservation needs this field");
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
