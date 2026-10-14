package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PrimarySweepForecastSequenceRangeRule rule = new PrimarySweepForecastSequenceRangeRule(64, 80);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
