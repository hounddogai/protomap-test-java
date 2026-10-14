package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractRecordWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FallbackContractRecordWeightRangeRule rule = new FallbackContractRecordWeightRangeRule(1.1, 145.6);
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("x", "y");
        item.setWeight(147.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
