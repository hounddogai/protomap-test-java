package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScenarioAuditNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalScenarioAuditNameLengthRule rule = new RegionalScenarioAuditNameLengthRule(16);
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
