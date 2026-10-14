package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalCommitmentMappingTitleLengthRule rule = new GlobalCommitmentMappingTitleLengthRule(32);
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
