package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ScheduledCovenantAuditDurationMinutesRangeRule rule = new ScheduledCovenantAuditDurationMinutesRangeRule(16, 64);
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("x", "y");
        item.setDurationMinutes(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
