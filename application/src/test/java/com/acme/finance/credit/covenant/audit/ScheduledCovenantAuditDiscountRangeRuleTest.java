package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduledCovenantAuditDiscountRangeRule rule = new ScheduledCovenantAuditDiscountRangeRule(8.7, 2759.2);
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("x", "y");
        item.setDiscount(2760.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
