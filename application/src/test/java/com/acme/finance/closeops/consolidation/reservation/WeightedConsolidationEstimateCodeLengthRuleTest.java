package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedConsolidationEstimateCodeLengthRule rule = new WeightedConsolidationEstimateCodeLengthRule(255);
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
