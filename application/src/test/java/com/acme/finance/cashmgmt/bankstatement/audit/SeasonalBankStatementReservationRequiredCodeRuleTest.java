package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalBankStatementReservationRequiredCodeRule rule = new SeasonalBankStatementReservationRequiredCodeRule(
                "seasonal bank statement reservation needs a value");
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
