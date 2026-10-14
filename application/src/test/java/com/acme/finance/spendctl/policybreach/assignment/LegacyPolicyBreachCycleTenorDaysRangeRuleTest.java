package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LegacyPolicyBreachCycleTenorDaysRangeRule rule = new LegacyPolicyBreachCycleTenorDaysRangeRule(255, 3600);
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
