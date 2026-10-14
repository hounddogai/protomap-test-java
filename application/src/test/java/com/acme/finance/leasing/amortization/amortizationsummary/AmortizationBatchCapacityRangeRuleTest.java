package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBatchCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        AmortizationBatchCapacityRangeRule rule = new AmortizationBatchCapacityRangeRule(32, 255);
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
