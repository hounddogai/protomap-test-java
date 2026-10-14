package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAdjustmentPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CovenantAdjustmentPrincipalRangeRule rule = new CovenantAdjustmentPrincipalRangeRule(3.1, 1552.9);
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("x", "y");
        item.setPrincipal(1554.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
