package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalCommitmentMappingCodeLengthRule rule = new GlobalCommitmentMappingCodeLengthRule(32);
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
