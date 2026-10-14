package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveRatingCycleRequiredTitleRule rule = new AdaptiveRatingCycleRequiredTitleRule("adaptive rating cycle needs a value");
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
