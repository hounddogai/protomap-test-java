package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledCovenantAuditRequiredLabelRule rule = new ScheduledCovenantAuditRequiredLabelRule("scheduled covenant audit needs a value");
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
