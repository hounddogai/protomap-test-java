package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalReceiptReservationRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        GlobalReceiptReservationRequiredLedgerCodeRule rule = new GlobalReceiptReservationRequiredLedgerCodeRule("global receipt reservation needs a value");
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
