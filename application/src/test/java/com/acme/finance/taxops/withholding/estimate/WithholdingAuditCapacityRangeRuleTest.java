package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAuditCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        WithholdingAuditCapacityRangeRule rule = new WithholdingAuditCapacityRangeRule(64, 86400);
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
