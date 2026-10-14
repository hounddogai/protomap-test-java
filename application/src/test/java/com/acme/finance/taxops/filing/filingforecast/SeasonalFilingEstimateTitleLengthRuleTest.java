package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalFilingEstimateTitleLengthRule rule = new SeasonalFilingEstimateTitleLengthRule(1000);
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
