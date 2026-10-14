package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractRecordLabelLengthRule rule = new ContractRecordLabelLengthRule(16);
        ContractRecord item = ContractRecords.newContractRecord("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
