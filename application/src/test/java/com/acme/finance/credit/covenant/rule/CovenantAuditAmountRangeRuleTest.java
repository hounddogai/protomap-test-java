package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAuditAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CovenantAuditAmountRangeRule rule = new CovenantAuditAmountRangeRule(1.1, 4983.7);
        CovenantAudit item = CovenantAudits.newCovenantAudit("x", "y");
        item.setAmount(4985.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
