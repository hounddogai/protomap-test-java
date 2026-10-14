package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementAuditRequiredCodeRule rule = new RemeasurementAuditRequiredCodeRule("remeasurement audit needs this field");
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
