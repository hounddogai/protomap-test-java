package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScenarioAuditRequiredTitleRule rule = new ScenarioAuditRequiredTitleRule("scenario audit needs an entry");
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
