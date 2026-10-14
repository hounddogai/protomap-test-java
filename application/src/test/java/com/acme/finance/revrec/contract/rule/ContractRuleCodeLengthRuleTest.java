package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractRuleCodeLengthRule rule = new ContractRuleCodeLengthRule(86400);
        ContractRule item = ContractRules.newContractRule("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
