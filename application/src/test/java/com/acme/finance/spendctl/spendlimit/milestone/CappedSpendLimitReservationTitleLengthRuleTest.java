package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedSpendLimitReservationTitleLengthRule rule = new CappedSpendLimitReservationTitleLengthRule(80);
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
