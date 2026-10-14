package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLimitBreachAuditTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        GlobalLimitBreachAuditTenorDaysRangeRule rule = new GlobalLimitBreachAuditTenorDaysRangeRule(120, 255);
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
