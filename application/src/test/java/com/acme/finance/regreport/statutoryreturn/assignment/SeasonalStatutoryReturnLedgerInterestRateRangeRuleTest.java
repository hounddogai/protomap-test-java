package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SeasonalStatutoryReturnLedgerInterestRateRangeRule rule = new SeasonalStatutoryReturnLedgerInterestRateRangeRule(6.6, 433.0);
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("x", "y");
        item.setInterestRate(434.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
