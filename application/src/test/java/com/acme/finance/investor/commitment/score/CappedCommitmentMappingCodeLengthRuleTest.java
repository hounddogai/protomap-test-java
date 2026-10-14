package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCommitmentMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedCommitmentMappingCodeLengthRule rule = new CappedCommitmentMappingCodeLengthRule(16);
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
