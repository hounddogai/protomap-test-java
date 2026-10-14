package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryCommitmentAssignmentCodeLengthRule rule = new PrimaryCommitmentAssignmentCodeLengthRule(120);
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
