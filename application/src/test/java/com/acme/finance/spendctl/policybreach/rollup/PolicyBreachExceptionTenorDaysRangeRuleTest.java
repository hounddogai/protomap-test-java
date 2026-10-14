package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachExceptionTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PolicyBreachExceptionTenorDaysRangeRule rule = new PolicyBreachExceptionTenorDaysRangeRule(80, 80);
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
