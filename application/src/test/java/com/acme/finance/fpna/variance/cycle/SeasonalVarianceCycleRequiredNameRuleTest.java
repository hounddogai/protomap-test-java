package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SeasonalVarianceCycleRequiredNameRule rule = new SeasonalVarianceCycleRequiredNameRule("seasonal variance cycle needs this field");
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
