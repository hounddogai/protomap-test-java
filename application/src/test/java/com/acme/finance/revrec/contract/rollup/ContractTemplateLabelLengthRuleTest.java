package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractTemplateLabelLengthRule rule = new ContractTemplateLabelLengthRule(3600);
        ContractTemplate item = ContractTemplates.newContractTemplate("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
