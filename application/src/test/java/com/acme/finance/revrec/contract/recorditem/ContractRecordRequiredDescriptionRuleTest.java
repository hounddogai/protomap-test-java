package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRecordRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ContractRecordRequiredDescriptionRule rule = new ContractRecordRequiredDescriptionRule("contract record needs a value");
        ContractRecord item = ContractRecords.newContractRecord("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
