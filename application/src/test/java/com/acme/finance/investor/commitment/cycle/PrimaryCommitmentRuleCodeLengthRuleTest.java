package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryCommitmentRuleCodeLengthRule rule = new PrimaryCommitmentRuleCodeLengthRule(64);
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
