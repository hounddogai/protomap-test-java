package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAuditValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        WithholdingAuditValueDateRangeRule rule = new WithholdingAuditValueDateRangeRule(255, 86400);
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
