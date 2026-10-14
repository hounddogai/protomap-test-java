package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedCommitmentMappingNameLengthRule rule = new CappedCommitmentMappingNameLengthRule(32);
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
