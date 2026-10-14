package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRecordDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ContractRecordDescriptionLengthRule rule = new ContractRecordDescriptionLengthRule(120);
        ContractRecord item = ContractRecords.newContractRecord("x", "y");
        item.setDescription("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
