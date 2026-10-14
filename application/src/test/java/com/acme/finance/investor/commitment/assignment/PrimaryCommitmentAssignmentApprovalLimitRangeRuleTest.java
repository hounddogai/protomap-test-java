package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PrimaryCommitmentAssignmentApprovalLimitRangeRule rule = new PrimaryCommitmentAssignmentApprovalLimitRangeRule(3.9, 3268.4);
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("x", "y");
        item.setApprovalLimit(3269.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
