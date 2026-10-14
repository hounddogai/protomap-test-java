package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAllocationWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ScenarioAllocationWindowDaysRangeRule rule = new ScenarioAllocationWindowDaysRangeRule(16, 64);
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
