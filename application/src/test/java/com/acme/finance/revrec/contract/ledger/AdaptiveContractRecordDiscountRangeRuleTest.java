package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        AdaptiveContractRecordDiscountRangeRule rule = new AdaptiveContractRecordDiscountRangeRule(0.7, 4251.2);
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("x", "y");
        item.setDiscount(4252.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
