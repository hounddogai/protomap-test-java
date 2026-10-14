package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantVarianceRequiredCodeRule rule = new CovenantVarianceRequiredCodeRule("covenant variance needs an entry");
        CovenantVariance item = CovenantVariances.newCovenantVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
