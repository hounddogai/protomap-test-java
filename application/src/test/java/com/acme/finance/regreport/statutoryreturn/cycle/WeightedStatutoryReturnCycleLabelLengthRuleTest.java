package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedStatutoryReturnCycleLabelLengthRule rule = new WeightedStatutoryReturnCycleLabelLengthRule(1000);
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
