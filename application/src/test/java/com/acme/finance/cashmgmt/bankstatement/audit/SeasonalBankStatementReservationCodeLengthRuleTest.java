package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalBankStatementReservationCodeLengthRule rule = new SeasonalBankStatementReservationCodeLengthRule(86400);
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
