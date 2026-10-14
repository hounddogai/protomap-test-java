package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyPolicyBreachCycleRequiredCodeRule rule = new LegacyPolicyBreachCycleRequiredCodeRule("legacy policy breach cycle needs a value");
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
