package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractScoreCodeLengthRule rule = new ContractScoreCodeLengthRule(16);
        ContractScore item = ContractScores.newContractScore("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
