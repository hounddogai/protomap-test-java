package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantCycleRequiredCodeRule rule = new CovenantCycleRequiredCodeRule("covenant cycle needs an entry");
        CovenantCycle item = CovenantCycles.newCovenantCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
