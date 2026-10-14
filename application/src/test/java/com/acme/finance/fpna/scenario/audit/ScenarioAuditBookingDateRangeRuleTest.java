package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAuditBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ScenarioAuditBookingDateRangeRule rule = new ScenarioAuditBookingDateRangeRule(86400, 86400);
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
