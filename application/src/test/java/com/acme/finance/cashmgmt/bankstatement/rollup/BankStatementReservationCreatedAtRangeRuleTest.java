package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementReservationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        BankStatementReservationCreatedAtRangeRule rule = new BankStatementReservationCreatedAtRangeRule(32, 86400);
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
