package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalCommitmentMappingRequiredTitleRule rule = new GlobalCommitmentMappingRequiredTitleRule("global commitment mapping needs a value");
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
