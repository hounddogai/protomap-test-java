package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseEstimateRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        PeriodCloseEstimateRequiredLedgerCodeRule rule = new PeriodCloseEstimateRequiredLedgerCodeRule("period close estimate needs this field");
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
