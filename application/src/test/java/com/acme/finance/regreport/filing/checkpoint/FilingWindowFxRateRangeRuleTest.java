package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingWindowFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        FilingWindowFxRateRangeRule rule = new FilingWindowFxRateRangeRule(3.2, 4080.4);
        FilingWindow item = FilingWindows.newFilingWindow("x", "y");
        item.setFxRate(4081.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
