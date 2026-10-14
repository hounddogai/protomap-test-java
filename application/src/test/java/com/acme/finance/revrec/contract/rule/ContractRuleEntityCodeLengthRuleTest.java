package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRuleEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ContractRuleEntityCodeLengthRule rule = new ContractRuleEntityCodeLengthRule(32);
        ContractRule item = ContractRules.newContractRule("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
