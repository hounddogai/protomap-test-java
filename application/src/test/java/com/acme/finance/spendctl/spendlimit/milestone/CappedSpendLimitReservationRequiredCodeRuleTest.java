package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedSpendLimitReservationRequiredCodeRule rule = new CappedSpendLimitReservationRequiredCodeRule("capped spend limit reservation needs an entry");
        CappedSpendLimitReservation item = CappedSpendLimitReservations.newCappedSpendLimitReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
