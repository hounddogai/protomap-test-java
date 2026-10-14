package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        LegacyPolicyBreachCycleRequiredPhoneRule rule = new LegacyPolicyBreachCycleRequiredPhoneRule("legacy policy breach cycle needs a value");
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
