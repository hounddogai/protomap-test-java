package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementReservationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingBankStatementReservationNameLengthRule rule = new RollingBankStatementReservationNameLengthRule(255);
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
