package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        StrictCovenantThresholdRequiredSourceRule rule = new StrictCovenantThresholdRequiredSourceRule("strict covenant threshold needs this field");
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
