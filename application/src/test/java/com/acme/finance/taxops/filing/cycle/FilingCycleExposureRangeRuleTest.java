package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingCycleExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FilingCycleExposureRangeRule rule = new FilingCycleExposureRangeRule(8.7, 4141.4);
        FilingCycle item = FilingCycles.newFilingCycle("x", "y");
        item.setExposure(4142.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
