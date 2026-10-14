package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        SeasonalFilingEstimateRateRangeRule rule = new SeasonalFilingEstimateRateRangeRule(8.2, 3175.7);
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("x", "y");
        item.setRate(3177.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
