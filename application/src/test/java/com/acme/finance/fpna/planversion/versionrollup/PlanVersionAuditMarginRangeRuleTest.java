package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAuditMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PlanVersionAuditMarginRangeRule rule = new PlanVersionAuditMarginRangeRule(9.4, 4729.3);
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("x", "y");
        item.setMargin(4730.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
