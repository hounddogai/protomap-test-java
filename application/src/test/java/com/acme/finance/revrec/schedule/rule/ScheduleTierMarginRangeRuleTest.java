package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTierMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ScheduleTierMarginRangeRule rule = new ScheduleTierMarginRangeRule(9.2, 2409.8);
        ScheduleTier item = ScheduleTiers.newScheduleTier("x", "y");
        item.setMargin(2411.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
