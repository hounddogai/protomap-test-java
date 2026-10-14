package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ContractRecordRequiredNameRule rule = new ContractRecordRequiredNameRule("contract record needs this field");
        ContractRecord item = ContractRecords.newContractRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
