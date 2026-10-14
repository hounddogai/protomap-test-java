package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedStatutoryReturnCycleRequiredLabelRule rule = new WeightedStatutoryReturnCycleRequiredLabelRule("weighted statutory return cycle needs an entry");
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
