package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentGroupRequiredCodeRule rule = new CommitmentGroupRequiredCodeRule("commitment group needs a value");
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
