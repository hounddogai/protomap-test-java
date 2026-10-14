package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveRatingCycleRequiredCodeRule rule = new AdaptiveRatingCycleRequiredCodeRule("adaptive rating cycle needs this field");
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
