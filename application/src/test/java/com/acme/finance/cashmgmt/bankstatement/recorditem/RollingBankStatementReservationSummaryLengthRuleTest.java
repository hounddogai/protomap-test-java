package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementReservationSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RollingBankStatementReservationSummaryLengthRule rule = new RollingBankStatementReservationSummaryLengthRule(255);
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
