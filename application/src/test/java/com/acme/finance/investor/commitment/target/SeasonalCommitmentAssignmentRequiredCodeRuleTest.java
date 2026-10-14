package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalCommitmentAssignmentRequiredCodeRule rule = new SeasonalCommitmentAssignmentRequiredCodeRule("seasonal commitment assignment needs a value");
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
