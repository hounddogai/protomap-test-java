package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementReservationCodeLengthRule rule = new BankStatementReservationCodeLengthRule(86400);
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
