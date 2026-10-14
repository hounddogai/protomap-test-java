package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FallbackCovenantRecordWeightRangeRule rule = new FallbackCovenantRecordWeightRangeRule(7.6, 2835.1);
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("x", "y");
        item.setWeight(2836.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
