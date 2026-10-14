package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantThresholdRequiredCodeRule rule = new CovenantThresholdRequiredCodeRule("covenant threshold needs an entry");
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
