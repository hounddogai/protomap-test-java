package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantTargetRequiredCodeRule rule = new CovenantTargetRequiredCodeRule("covenant target needs a value");
        CovenantTarget item = CovenantTargets.newCovenantTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
