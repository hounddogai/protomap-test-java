package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBatchRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AmortizationBatchRevisionRangeRule rule = new AmortizationBatchRevisionRangeRule(16, 32);
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("x", "y");
        item.setRevision(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
