package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScenarioAuditRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalScenarioAuditRequiredNameRule rule = new RegionalScenarioAuditRequiredNameRule("regional scenario audit needs this field");
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
