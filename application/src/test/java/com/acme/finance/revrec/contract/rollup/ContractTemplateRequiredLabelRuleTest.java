package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ContractTemplateRequiredLabelRule rule = new ContractTemplateRequiredLabelRule("contract template needs this field");
        ContractTemplate item = ContractTemplates.newContractTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
