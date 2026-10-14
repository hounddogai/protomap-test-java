package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantVarianceRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CovenantVarianceRequiredLocaleRule rule = new CovenantVarianceRequiredLocaleRule("covenant variance needs this field");
        CovenantVariance item = CovenantVariances.newCovenantVariance("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
