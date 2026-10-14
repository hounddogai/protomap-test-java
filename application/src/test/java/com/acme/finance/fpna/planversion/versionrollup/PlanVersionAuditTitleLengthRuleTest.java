package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAuditTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionAuditTitleLengthRule rule = new PlanVersionAuditTitleLengthRule(3600);
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
