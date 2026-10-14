package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalCommitmentAssignmentCodeLengthRule rule = new SeasonalCommitmentAssignmentCodeLengthRule(64);
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
