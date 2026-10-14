package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LegacyRightOfUseAuditOwnerIdLengthRule rule = new LegacyRightOfUseAuditOwnerIdLengthRule(1000);
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
