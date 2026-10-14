package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        SeasonalCommitmentAssignmentGlAccountLengthRule rule = new SeasonalCommitmentAssignmentGlAccountLengthRule(80);
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
