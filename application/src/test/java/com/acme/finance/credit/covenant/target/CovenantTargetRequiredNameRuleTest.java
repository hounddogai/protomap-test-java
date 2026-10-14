package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantTargetRequiredNameRule rule = new CovenantTargetRequiredNameRule("covenant target needs a value");
        CovenantTarget item = CovenantTargets.newCovenantTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
