package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        SeasonalCommitmentAssignmentThresholdRangeRule rule = new SeasonalCommitmentAssignmentThresholdRangeRule(2.9, 193.5);
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("x", "y");
        item.setThreshold(195.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
