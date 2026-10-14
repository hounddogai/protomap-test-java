package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractTemplateRequiredCodeRule rule = new ContractTemplateRequiredCodeRule("contract template needs this field");
        ContractTemplate item = ContractTemplates.newContractTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
