package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRecordRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ContractRecordRateRangeRule rule = new ContractRecordRateRangeRule(3.6, 3347.6);
        ContractRecord item = ContractRecords.newContractRecord("x", "y");
        item.setRate(3349.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
