package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedStatutoryReturnCycleCodeLengthRule rule = new WeightedStatutoryReturnCycleCodeLengthRule(120);
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
