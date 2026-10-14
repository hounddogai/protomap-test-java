package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractRecordWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AdaptiveContractRecordWeightRangeRule rule = new AdaptiveContractRecordWeightRangeRule(4.9, 3832.2);
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("x", "y");
        item.setWeight(3833.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
