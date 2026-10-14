package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        WeightedStatutoryReturnCycleVersionRangeRule rule = new WeightedStatutoryReturnCycleVersionRangeRule(32, 86400);
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
