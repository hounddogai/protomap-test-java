package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalRightOfUseAuditCodeLengthRule rule = new SeasonalRightOfUseAuditCodeLengthRule(16);
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
