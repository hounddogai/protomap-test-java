package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictCovenantThresholdRequiredCodeRule rule = new StrictCovenantThresholdRequiredCodeRule("strict covenant threshold needs an entry");
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
