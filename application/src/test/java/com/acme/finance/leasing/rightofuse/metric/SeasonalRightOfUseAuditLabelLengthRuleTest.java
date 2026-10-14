package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalRightOfUseAuditLabelLengthRule rule = new SeasonalRightOfUseAuditLabelLengthRule(255);
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
