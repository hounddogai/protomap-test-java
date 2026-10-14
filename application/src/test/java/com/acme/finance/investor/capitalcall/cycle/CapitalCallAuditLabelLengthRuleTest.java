package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CapitalCallAuditLabelLengthRule rule = new CapitalCallAuditLabelLengthRule(3600);
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
