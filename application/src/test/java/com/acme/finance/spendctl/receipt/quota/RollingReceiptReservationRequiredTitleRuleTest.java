package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingReceiptReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingReceiptReservationRequiredTitleRule rule = new RollingReceiptReservationRequiredTitleRule("rolling receipt reservation needs a value");
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
