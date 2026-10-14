package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PrimaryCommitmentAssignmentRequiredCounterpartyRule rule = new PrimaryCommitmentAssignmentRequiredCounterpartyRule(
                "primary commitment assignment needs this field");
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
