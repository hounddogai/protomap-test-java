package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingCovenantCycleRequiredNameRule rule = new RollingCovenantCycleRequiredNameRule("rolling covenant cycle needs a value");
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
