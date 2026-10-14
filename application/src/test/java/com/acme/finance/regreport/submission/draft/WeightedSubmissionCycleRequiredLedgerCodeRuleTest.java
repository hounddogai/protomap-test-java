package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        WeightedSubmissionCycleRequiredLedgerCodeRule rule = new WeightedSubmissionCycleRequiredLedgerCodeRule("weighted submission cycle needs this field");
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
