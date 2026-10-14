package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractScorePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ContractScorePhoneLengthRule rule = new ContractScorePhoneLengthRule(64);
        ContractScore item = ContractScores.newContractScore("x", "y");
        item.setPhone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
