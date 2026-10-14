package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        WeightedStatutoryReturnCycleAttemptsRangeRule rule = new WeightedStatutoryReturnCycleAttemptsRangeRule(80, 86400);
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
