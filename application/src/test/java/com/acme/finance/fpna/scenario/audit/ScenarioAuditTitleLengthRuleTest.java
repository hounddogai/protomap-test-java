package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAuditTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScenarioAuditTitleLengthRule rule = new ScenarioAuditTitleLengthRule(120);
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
