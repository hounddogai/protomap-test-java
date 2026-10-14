package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantBaselineRequiredNameRule rule = new CovenantBaselineRequiredNameRule("covenant baseline needs this field");
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
