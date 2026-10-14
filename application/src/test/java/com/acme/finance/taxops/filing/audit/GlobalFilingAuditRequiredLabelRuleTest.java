package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalFilingAuditRequiredLabelRule rule = new GlobalFilingAuditRequiredLabelRule("global filing audit needs an entry");
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
