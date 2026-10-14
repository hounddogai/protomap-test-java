package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalBankStatementReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalBankStatementReservationRequiredTitleRule rule = new SeasonalBankStatementReservationRequiredTitleRule(
                "seasonal bank statement reservation needs this field");
        SeasonalBankStatementReservation item = SeasonalBankStatementReservations.newSeasonalBankStatementReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
