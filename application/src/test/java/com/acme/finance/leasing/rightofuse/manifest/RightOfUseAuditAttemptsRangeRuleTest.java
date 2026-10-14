package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAuditAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RightOfUseAuditAttemptsRangeRule rule = new RightOfUseAuditAttemptsRangeRule(80, 255);
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
