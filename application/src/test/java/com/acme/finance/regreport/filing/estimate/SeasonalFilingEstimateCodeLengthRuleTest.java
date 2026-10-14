package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalFilingEstimateCodeLengthRule rule = new SeasonalFilingEstimateCodeLengthRule(86400);
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
