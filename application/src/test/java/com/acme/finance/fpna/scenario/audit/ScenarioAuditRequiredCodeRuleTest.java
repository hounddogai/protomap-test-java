package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioAuditRequiredCodeRule rule = new ScenarioAuditRequiredCodeRule("scenario audit needs this field");
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
