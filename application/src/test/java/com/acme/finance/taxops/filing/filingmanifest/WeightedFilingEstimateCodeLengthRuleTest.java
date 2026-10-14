package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedFilingEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedFilingEstimateCodeLengthRule rule = new WeightedFilingEstimateCodeLengthRule(32);
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
