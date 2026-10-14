package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalFilingEstimateCodeLengthRule rule = new SeasonalFilingEstimateCodeLengthRule(3600);
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
