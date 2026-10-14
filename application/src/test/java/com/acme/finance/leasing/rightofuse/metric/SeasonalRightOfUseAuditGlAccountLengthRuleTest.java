package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        SeasonalRightOfUseAuditGlAccountLengthRule rule = new SeasonalRightOfUseAuditGlAccountLengthRule(255);
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
