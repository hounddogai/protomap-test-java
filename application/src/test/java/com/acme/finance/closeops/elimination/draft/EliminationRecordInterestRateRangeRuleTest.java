package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRecordInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        EliminationRecordInterestRateRangeRule rule = new EliminationRecordInterestRateRangeRule(5.5, 58.9);
        EliminationRecord item = EliminationRecords.newEliminationRecord("x", "y");
        item.setInterestRate(60.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
