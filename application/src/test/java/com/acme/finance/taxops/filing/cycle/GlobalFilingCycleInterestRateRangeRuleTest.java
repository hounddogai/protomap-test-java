package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        GlobalFilingCycleInterestRateRangeRule rule = new GlobalFilingCycleInterestRateRangeRule(1.2, 2260.0);
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("x", "y");
        item.setInterestRate(2261.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
