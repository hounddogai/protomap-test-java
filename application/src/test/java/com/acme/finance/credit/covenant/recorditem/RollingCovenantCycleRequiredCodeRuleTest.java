package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingCovenantCycleRequiredCodeRule rule = new RollingCovenantCycleRequiredCodeRule("rolling covenant cycle needs this field");
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
