package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualRightOfUseAuditRequiredLabelRule rule = new ManualRightOfUseAuditRequiredLabelRule("manual right of use audit needs this field");
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
