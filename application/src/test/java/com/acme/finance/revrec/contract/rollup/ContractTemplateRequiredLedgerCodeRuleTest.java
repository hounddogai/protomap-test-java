package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractTemplateRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ContractTemplateRequiredLedgerCodeRule rule = new ContractTemplateRequiredLedgerCodeRule("contract template needs this field");
        ContractTemplate item = ContractTemplates.newContractTemplate("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
