package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        BatchedConsolidationTargetTaxRateRangeRule rule = new BatchedConsolidationTargetTaxRateRangeRule(5.2, 1836.2);
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("x", "y");
        item.setTaxRate(1837.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
