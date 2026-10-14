package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        WeightedPeriodCloseEstimateRequiredLedgerCodeRule rule = new WeightedPeriodCloseEstimateRequiredLedgerCodeRule("weighted period close estimate needs an entry");
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
