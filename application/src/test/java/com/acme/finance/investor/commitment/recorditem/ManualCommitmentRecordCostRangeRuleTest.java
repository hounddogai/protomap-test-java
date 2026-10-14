package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCommitmentRecordCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ManualCommitmentRecordCostRangeRule rule = new ManualCommitmentRecordCostRangeRule(8.2, 3235.2);
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("x", "y");
        item.setCost(3236.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
